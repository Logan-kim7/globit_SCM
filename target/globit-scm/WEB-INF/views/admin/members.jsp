<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">회원 권한 관리</h2>
<p class="page-desc">회원의 권한(관리자/일반사용자)을 변경할 수 있습니다.</p>

<div class="btn-area">
    <a href="${cp}/admin/logs" class="btn btn-sub">활동 로그 보기</a>
</div>

<table class="data-table">
    <thead>
    <tr>
        <th>아이디</th>
        <th>사원번호</th>
        <th>소속</th>
        <th>직위</th>
        <th>직책</th>
        <th>전화번호</th>
        <th>가입일시</th>
        <th>현재 권한</th>
        <th style="width:180px;">권한 변경</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty members}">
            <tr><td colspan="9" class="empty">회원이 없습니다.</td></tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="m" items="${members}">
                <tr>
                    <td>${m.username}</td>
                    <td>${m.empNo}</td>
                    <td>${m.dept}</td>
                    <td>${m.position}</td>
                    <td>${m.duty}</td>
                    <td>${m.phone}</td>
                    <td>
                        <c:if test="${not empty m.createdAt}">
                            ${fn:replace(fn:substring(m.createdAt, 0, 16), 'T', ' ')}
                        </c:if>
                    </td>
                    <td>${m.roleLabel}</td>
                    <td>
                        <form method="post" action="${cp}/admin/members/role" class="inline-form">
                            <input type="hidden" name="id" value="${m.id}">
                            <input type="hidden" name="username" value="${m.username}">
                            <select name="role">
                                <option value="USER"  <c:if test="${m.role == 'USER'}">selected</c:if>>일반사용자</option>
                                <option value="ADMIN" <c:if test="${m.role == 'ADMIN'}">selected</c:if>>관리자</option>
                            </select>
                            <button type="submit" class="btn btn-primary">변경</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
