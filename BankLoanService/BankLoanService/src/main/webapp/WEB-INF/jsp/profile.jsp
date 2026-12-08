<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Profile | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="section-head"><div><span class="eyebrow">MY ACCOUNT</span><h1>Customer profile</h1></div><a class="button outline" href="${ctx}/customer/home">Dashboard</a></section><section class="card profile"><div class="avatar">B</div><h2><c:out value="${customer.name}"/></h2><dl class="details"><div><dt>Customer ID</dt><dd>#${customer.id}</dd></div><div><dt>Username</dt><dd><c:out value="${customer.username}"/></dd></div><div><dt>Email</dt><dd><c:out value="${customer.email}"/></dd></div><div><dt>Mobile</dt><dd><c:out value="${customer.mobile}"/></dd></div></dl></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
