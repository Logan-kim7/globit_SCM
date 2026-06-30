<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">소모량 통계</h2>
<p class="page-desc">출고(소모) 수량을 기간별로 집계합니다. 기간 단위와 보기 방식을 선택하세요.</p>

<%-- 조회 조건 (GET 으로 다시 요청) --%>
<form method="get" action="${cp}/consumption/stats" class="search-bar">
    <select name="unit">
        <option value="DAY"   <c:if test="${unit == 'DAY'}">selected</c:if>>일간</option>
        <option value="MONTH" <c:if test="${unit == 'MONTH'}">selected</c:if>>월간</option>
        <option value="YEAR"  <c:if test="${unit == 'YEAR'}">selected</c:if>>년간</option>
    </select>

    <select name="mode">
        <option value="total"   <c:if test="${mode == 'total'}">selected</c:if>>전체 합계</option>
        <option value="product" <c:if test="${mode == 'product'}">selected</c:if>>부품별</option>
    </select>

    <select name="productId">
        <option value="">전체 부품</option>
        <c:forEach var="p" items="${products}">
            <option value="${p.id}" <c:if test="${productId == p.id}">selected</c:if>>
                ${p.partNo} - ${p.name}
            </option>
        </c:forEach>
    </select>

    <button type="submit" class="btn btn-primary">조회</button>
    <a href="${cp}/consumption/stats" class="btn btn-sub">초기화</a>
</form>

<table class="data-table">
    <thead>
    <tr>
        <th>기간</th>
        <c:if test="${mode == 'product'}">
            <th>부품번호</th>
            <th>제품명</th>
        </c:if>
        <th class="right">소모량(출고)</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty rows}">
            <tr>
                <td colspan="${mode == 'product' ? 4 : 2}" class="empty">집계된 소모 내역이 없습니다.</td>
            </tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="r" items="${rows}">
                <tr>
                    <td>${r.period}</td>
                    <c:if test="${mode == 'product'}">
                        <td>${r.partNo}</td>
                        <td>${r.productName}</td>
                    </c:if>
                    <td class="right"><fmt:formatNumber value="${r.totalOut}" type="number"/></td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
