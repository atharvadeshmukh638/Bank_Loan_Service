<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>My applications | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="section-head"><div><span class="eyebrow">APPLICATION TRACKING</span><h1>My loan applications</h1></div><a class="button" href="${ctx}/customer/loans/apply">+ Apply for loan</a></section><section class="card"><%@ include file="parts/loan-table.jspf" %></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
