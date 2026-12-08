package com.tka.config;
import com.tka.model.Role;
import jakarta.servlet.http.*;
import java.util.UUID;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;

@Component
public class SessionInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Use the matched MVC route, not the raw URL, to also cover encoded or parameterized paths.
        Object matched = request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
        String path = matched == null ? request.getServletPath() : matched.toString();
        HttpSession session = request.getSession();
        if (session.getAttribute("csrfToken") == null) session.setAttribute("csrfToken", UUID.randomUUID().toString());
        response.setHeader("Cache-Control", "no-store");
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-Frame-Options", "DENY");
        if ("POST".equalsIgnoreCase(request.getMethod()) && !session.getAttribute("csrfToken").equals(request.getParameter("_csrf"))) {
            response.sendError(403, "Invalid request token"); return false;
        }
        boolean customer = path.equals("/customer") || path.startsWith("/customer/");
        boolean admin = (path.equals("/admin") || path.startsWith("/admin/")) && !path.equals("/admin/login");
        if (customer || admin) {
            if (session.getAttribute("userId") == null) {
                response.sendRedirect(request.getContextPath() + (admin ? "/admin/login" : "/login")); return false;
            }
            Role required = admin ? Role.ADMIN : Role.CUSTOMER;
            if (session.getAttribute("role") != required) { response.sendError(403); return false; }
        }
        return true;
    }
}
