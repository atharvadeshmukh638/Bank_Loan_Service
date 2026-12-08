<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Login | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="auth card"><span class="eyebrow">${adminLogin ? 'ADMIN PORTAL' : 'CUSTOMER PORTAL'}</span><h1>${adminLogin ? 'Administrator login' : 'Welcome back'}</h1><p class="muted">Sign in to ${adminLogin ? 'review loan applications' : 'manage your loan applications'}.</p><form method="post" action="${ctx}${adminLogin ? '/admin/login' : '/login'}" class="form"><input type="hidden" name="_csrf" value="${sessionScope.csrfToken}"><label>Username<input name="username" required maxlength="40" autocomplete="username" placeholder="Enter username"></label><label>Password<input type="password" name="password" required maxlength="72" autocomplete="current-password" placeholder="Enter password"></label><button type="submit" class="button full">Sign in</button></form><c:choose><c:when test="${adminLogin}"><p class="muted">Customer? <a href="${ctx}/login">Customer login</a></p></c:when><c:otherwise><p class="muted">New customer? <a href="${ctx}/register">Create an account</a></p></c:otherwise></c:choose></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
