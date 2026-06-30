<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">BOM 목록</h2>
<p class="page-desc">자재명세서(BOM) 목록입니다. [보기]에서 개요와 부품을 확인하고, [복사]로 새 BOM 을 빠르게 만들 수 있습니다.</p>

<div class="btn-area">
    <a href="${cp}/bom/new" class="btn btn-primary">+ BOM 만들기</a>
</div>

<table class="data-table">
    <thead>
    <tr>
        <th style="width:60px;">번호</th>
        <th>제목</th>
        <th class="right">부품수</th>
        <th class="right">총 금액</th>
        <th>작성자</th>
        <th>작성일</th>
        <th style="width:200px;">관리</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty boms}">
            <tr><td colspan="7" class="empty">등록된 BOM 이 없습니다.</td></tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="b" items="${boms}">
                <tr>
                    <td>${b.id}</td>
                    <td><a href="${cp}/bom/view?id=${b.id}">${b.title}</a></td>
                    <td class="right"><fmt:formatNumber value="${b.itemCount}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${b.totalAmount}" type="number"/></td>
                    <td>${not empty b.createdByName ? b.createdByName : b.createdBy}</td>
                    <td>
                        <c:if test="${not empty b.createdAt}">
                            ${fn:replace(fn:substring(b.createdAt, 0, 16), 'T', ' ')}
                        </c:if>
                    </td>
                    <td>
                        <div class="row-actions">
                            <a href="${cp}/bom/view?id=${b.id}" class="btn btn-sub btn-sm">보기</a>
                            <form method="post" action="${cp}/bom/copy" class="inline-form">
                                <input type="hidden" name="id" value="${b.id}">
                                <button type="submit" class="btn btn-sub btn-sm">복사</button>
                            </form>
                            <form method="post" action="${cp}/bom/delete" class="inline-form"
                                  onsubmit="return confirm('이 BOM 을 삭제할까요?');">
                                <input type="hidden" name="id" value="${b.id}">
                                <button type="submit" class="btn btn-danger btn-sm">삭제</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
