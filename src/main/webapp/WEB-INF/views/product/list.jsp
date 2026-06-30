<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">제품 목록</h2>
<p class="page-desc">등록된 제품 목록입니다. 재고가 최저 유지량보다 적으면 <b style="color:#dc2626;">빨간색</b>으로 표시되고 “구매요망”이 나타납니다.</p>

<div class="btn-area">
    <a href="${cp}/product/register" class="btn btn-primary">+ 제품 등록</a>
</div>

<!-- 검색 / 카테고리 필터 -->
<form method="get" action="${cp}/product/list" class="search-bar">
    <select name="category">
        <option value="전체" <c:if test="${category == '전체'}">selected</c:if>>전체 카테고리</option>
        <c:forEach var="cat" items="${categories}">
            <option value="${cat}" <c:if test="${category == cat}">selected</c:if>>${cat}</option>
        </c:forEach>
    </select>
    <input type="text" name="keyword" value="${keyword}" placeholder="부품번호 또는 제품명 검색">
    <button type="submit" class="btn btn-primary">검색</button>
    <a href="${cp}/product/list" class="btn btn-sub">초기화</a>
</form>

<table class="data-table">
    <thead>
    <tr>
        <th style="width:60px;">사진</th>
        <th>부품번호</th>
        <th>제품명</th>
        <th>카테고리</th>
        <th class="right">재고</th>
        <th class="right">최저유지량</th>
        <th class="right">단가</th>
        <th class="right">금액</th>
        <th>보관구역</th>
        <th>구매사이트</th>
        <th>작성인</th>
        <th style="width:120px;">관리</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty products}">
            <tr><td colspan="12" class="empty">표시할 제품이 없습니다.</td></tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="p" items="${products}">
                <tr>
                    <td>
                        <c:choose>
                            <c:when test="${not empty p.photoPath}">
                                <img src="${cp}/upload/${p.photoPath}" alt="사진" class="thumb">
                            </c:when>
                            <c:otherwise>
                                <span class="no-photo">없음</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${p.partNo}</td>
                    <td>${p.name}</td>
                    <td>${p.category}</td>
                    <td class="right">
                        <c:choose>
                            <c:when test="${p.lowStock}">
                                <span class="stock-low"><fmt:formatNumber value="${p.stock}" type="number"/></span>
                                <span class="badge badge-danger">구매요망</span>
                            </c:when>
                            <c:otherwise>
                                <fmt:formatNumber value="${p.stock}" type="number"/>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td class="right">
                        <c:if test="${p.minStock > 0}"><fmt:formatNumber value="${p.minStock}" type="number"/></c:if>
                        <c:if test="${p.minStock <= 0}"><span class="no-photo">-</span></c:if>
                    </td>
                    <td class="right"><fmt:formatNumber value="${p.unitPrice}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${p.totalAmount}" type="number"/></td>
                    <td>${p.storageArea}</td>
                    <td>
                        <c:if test="${not empty p.purchaseUrl}">
                            <a href="${p.purchaseUrl}" target="_blank">바로가기</a>
                        </c:if>
                    </td>
                    <td>${not empty p.createdByName ? p.createdByName : p.createdBy}</td>
                    <td>
                        <div class="row-actions">
                            <a href="${cp}/product/edit?id=${p.id}" class="btn btn-sub btn-sm">수정</a>
                            <form method="post" action="${cp}/product/delete" class="inline-form"
                                  onsubmit="return confirm('정말 삭제하시겠습니까?\n관련 입출고 이력도 함께 삭제됩니다.');">
                                <input type="hidden" name="id" value="${p.id}">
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
