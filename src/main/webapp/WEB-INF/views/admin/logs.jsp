<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">활동 로그</h2>
<p class="page-desc">누가 · 무엇을 · 언제 했는지 기록된 활동 내역입니다. (최신순)</p>

<div class="btn-area">
    <a href="${cp}/admin/members" class="btn btn-sub">회원 권한 관리</a>
</div>

<table class="data-table">
    <thead>
    <tr>
        <th style="width:60px;">번호</th>
        <th style="width:120px;">아이디</th>
        <th style="width:120px;">행동</th>
        <th>상세</th>
        <th style="width:160px;">일시</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty logs}">
            <tr><td colspan="5" class="empty">기록된 활동이 없습니다.</td></tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="log" items="${logs}">
                <tr>
                    <td>${log.id}</td>
                    <td>${log.username}</td>
                    <td>${log.action}</td>
                    <td>${log.detail}</td>
                    <td>
                        <c:if test="${not empty log.createdAt}">
                            ${fn:replace(fn:substring(log.createdAt, 0, 19), 'T', ' ')}
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
