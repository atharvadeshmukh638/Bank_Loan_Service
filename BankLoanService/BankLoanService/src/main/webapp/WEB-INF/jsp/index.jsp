<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Home | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="hero"><div><span class="eyebrow light">SIMPLE DIGITAL LENDING</span><h1>Financial goals.<br>One simple application.</h1><p>Explore loans, estimate your monthly EMI, apply online, and track every decision from one place.</p><div class="actions"><c:choose><c:when test="${sessionScope.role == 'CUSTOMER'}"><a class="button" href="${ctx}/customer/home">Open dashboard</a></c:when><c:when test="${sessionScope.role == 'ADMIN'}"><a class="button" href="${ctx}/admin/home">Open admin dashboard</a></c:when><c:otherwise><a class="button" href="${ctx}/register">Create an account</a><a class="button ghost" href="${ctx}/login">Customer login</a></c:otherwise></c:choose></div></div><aside class="hero-panel"><span class="eyebrow light">HOW IT WORKS</span><div><b>01</b> Choose your loan</div><div><b>02</b> Submit an application</div><div><b>03</b> Track the review status</div></aside></section><section class="section"><div class="section-head"><div><span class="eyebrow">LOAN PRODUCTS</span><h2>Find the loan you need</h2></div><span class="muted">Illustrative annual rates</span></div><%@ include file="parts/loan-cards.jspf" %></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
