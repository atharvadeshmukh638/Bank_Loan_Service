<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Admin dashboard | BankLoan</title><link rel="stylesheet" href="${ctx}/css/style.css"></head><body>
<%@ include file="parts/nav.jspf" %>
<main class="container">
<%@ include file="parts/messages.jspf" %>
<section class="section-head"><div><span class="eyebrow">ADMINISTRATION</span><h1>Loan review dashboard</h1><p class="muted">Review customer applications and record decisions.</p></div></section><div class="stats"><div class="card stat"><span>Pending</span><strong>${pending}</strong></div><div class="card stat"><span>Approved</span><strong>${approved}</strong></div><div class="card stat"><span>Rejected</span><strong>${rejected}</strong></div><div class="card stat"><span>Cancelled</span><strong>${cancelled}</strong></div></div><section class="section card"><div class="section-head"><h2>All applications</h2><form class="filter" action="${ctx}/admin/home" method="get"><label for="status">Filter:</label><select id="status" name="status"><option value="">All statuses</option><c:forEach var="status" items="${statuses}"><option value="${status}" ${selectedStatus == status ? 'selected' : ''}>${status}</option></c:forEach></select><button type="submit" class="button small">Apply</button></form></div><%@ include file="parts/loan-table.jspf" %></section>
</main><footer>BankLoan Service &middot; Educational demonstration only. Rates are illustrative.</footer></body></html>
