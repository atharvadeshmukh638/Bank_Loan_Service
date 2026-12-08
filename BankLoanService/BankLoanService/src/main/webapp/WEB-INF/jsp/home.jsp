<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Customer dashboard | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="section-head"><div><span class="eyebrow">CUSTOMER DASHBOARD</span><h1>Welcome, <c:out value="${sessionScope.displayName}"/></h1><p class="muted">Manage your applications and explore loan products.</p></div><a class="button" href="${ctx}/customer/loans/apply">+ New application</a></section><div class="stats"><div class="card stat"><span>All applications</span><strong>${loans.size()}</strong></div><div class="card stat"><span>Pending</span><strong>${pending}</strong></div><div class="card stat"><span>Approved</span><strong>${approved}</strong></div><div class="card stat"><span>Rejected</span><strong>${rejected}</strong></div></div><section class="section card"><div class="section-head"><h2>Your applications</h2><a href="${ctx}/customer/loans">View all</a></div><%@ include file="parts/loan-table.jspf" %></section><section class="section"><h2>Explore loans</h2><%@ include file="parts/loan-cards.jspf" %></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
