package com.tka.controller;
import com.tka.dto.RegisterForm;
import com.tka.model.*;
import com.tka.services.*;
import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerController {
    @Autowired private CustomerService customerService;
    @Autowired private LoanService loanService;
    @GetMapping("/") public String index(Model model) { model.addAttribute("loanTypes", LoanType.values()); return "index"; }
    @GetMapping("/login") public String loginPage(Model model) { model.addAttribute("adminLogin", false); return "login"; }
    @GetMapping("/register") public String registerPage(Model model) { model.addAttribute("registerForm", new RegisterForm()); return "register"; }
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registerForm") RegisterForm form, BindingResult result,
                           Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) { model.addAttribute("errors", result.getAllErrors()); return "register"; }
        try { customerService.register(form); }
        catch (IllegalArgumentException ex) { model.addAttribute("error", ex.getMessage()); return "register"; }
        catch (DataIntegrityViolationException ex) { model.addAttribute("error", "Username or email is already registered."); return "register"; }
        redirect.addFlashAttribute("success", "Registration successful. Please sign in."); return "redirect:/login";
    }
    @PostMapping("/login")
    public String verifyLogin(@RequestParam String username, @RequestParam String password, HttpServletRequest request, Model model) {
        var customer = customerService.verifyLogin(username, password, Role.CUSTOMER);
        if (customer.isEmpty()) { model.addAttribute("error", "Invalid username or password."); model.addAttribute("adminLogin", false); return "login"; }
        startSession(request, customer.get()); return "redirect:/customer/home";
    }
    static void startSession(HttpServletRequest request, Customer customer) {
        request.getSession().invalidate();
        HttpSession session = request.getSession(true);
        session.setAttribute("userId", customer.getId()); session.setAttribute("displayName", customer.getName());
        session.setAttribute("role", customer.getRole());
    }
    @GetMapping("/customer/home")
    public String home(@SessionAttribute("userId") Long id, Model model) {
        model.addAttribute("loans", loanService.getCustomerLoans(id));
        model.addAttribute("pending", loanService.countCustomer(id, LoanStatus.PENDING));
        model.addAttribute("approved", loanService.countCustomer(id, LoanStatus.APPROVED));
        model.addAttribute("rejected", loanService.countCustomer(id, LoanStatus.REJECTED));
        model.addAttribute("loanTypes", LoanType.values()); return "home";
    }
    @GetMapping("/customer/profile")
    public String profile(@SessionAttribute("userId") Long id, Model model) {
        model.addAttribute("customer", customerService.findById(id).orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND)));
        return "profile";
    }
    @PostMapping("/logout") public String logout(HttpSession session) { session.invalidate(); return "redirect:/"; }
}
