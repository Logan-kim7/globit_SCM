<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">입출고 / 재고</h2>
<p class="page-desc">
    제품을 검색하거나 카테고리로 거를 수 있습니다.
    표는 한 번에 ${pageSize}개씩 보이고, 더 보려면 표 안에서 위/아래로 스크롤하세요.
    <br>행을 클릭하면 재고와 최근 이력이 펼쳐집니다. 빈 곳을 클릭하면 닫힙니다.
</p>

<!-- 검색 영역 -->
<form method="get" action="${cp}/stock/list" class="search-bar">
    <select name="category">
        <option value="전체" <c:if test="${category == '전체'}">selected</c:if>>전체 카테고리</option>
        <c:forEach var="cat" items="${categories}">
            <option value="${cat}" <c:if test="${category == cat}">selected</c:if>>${cat}</option>
        </c:forEach>
    </select>
    <input type="text" name="keyword" value="${keyword}" placeholder="부품번호 또는 제품명 검색">
    <button type="submit" class="btn btn-primary">검색</button>
    <a href="${cp}/stock/list" class="btn btn-sub">초기화</a>
</form>

<!--
    표를 한 번에 ${pageSize}개 정도만 보이게 하고 나머지는 세로 스크롤로 본다.
    (행 높이 약 42px 기준으로 높이를 잡음)
-->
<div class="scroll-box" style="max-height: ${pageSize * 42}px;">
    <table class="data-table stock-table">
        <thead>
        <tr>
            <th>부품번호</th>
            <th>제품명</th>
            <th>카테고리</th>
            <th class="right">재고</th>
            <th>최근</th>
            <th class="right">수치</th>
        </tr>
        </thead>
        <tbody id="stock-body">
        <c:choose>
            <c:when test="${empty rows}">
                <tr><td colspan="6" class="empty">표시할 제품이 없습니다.</td></tr>
            </c:when>
            <c:otherwise>
                <c:forEach var="r" items="${rows}">
                    <!-- 클릭하면 아래 detail 행이 펼쳐진다 -->
                    <tr class="stock-row" data-product-id="${r.productId}">
                        <td>${r.partNo}</td>
                        <td>${r.name}</td>
                        <td>${r.category}</td>
                        <td class="right"><fmt:formatNumber value="${r.stock}" type="number"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${r.lastType == 'IN'}"><span class="badge badge-in">입고</span></c:when>
                                <c:when test="${r.lastType == 'OUT'}"><span class="badge badge-out">출고</span></c:when>
                                <c:otherwise>-</c:otherwise>
                            </c:choose>
                        </td>
                        <td class="right">
                            <c:if test="${r.lastType != null}">
                                <fmt:formatNumber value="${r.lastQuantity}" type="number"/>
                            </c:if>
                        </td>
                    </tr>
                    <!-- 아코디언으로 펼쳐질 상세 영역 (기본 숨김) -->
                    <tr class="detail-row" id="detail-${r.productId}" style="display:none;">
                        <td colspan="6">
                            <div class="detail-content" id="detail-content-${r.productId}">
                                불러오는 중...
                            </div>
                        </td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>

<%-- JS에서 사용할 값 --%>
<script>
    var contextPath = "${cp}";
</script>
<script src="${cp}/js/stock.js"></script>

<%@ include file="../common/footer.jsp" %>
