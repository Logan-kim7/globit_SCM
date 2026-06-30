<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">제품 목록</h2>
<p class="page-desc">등록된 제품 목록입니다.</p>

<div class="btn-area">
    <a href="${cp}/product/register" class="btn btn-primary">+ 제품 등록</a>
</div>

<table class="data-table">
    <thead>
    <tr>
        <th style="width:70px;">사진</th>
        <th>부품번호</th>
        <th>제품명</th>
        <th>카테고리</th>
        <th class="right">단가</th>
        <th class="right">부가세</th>
        <th class="right">배송비</th>
        <th class="right">금액</th>
        <th>보관구역</th>
        <th>구매사이트</th>
        <th>작성인</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty products}">
            <tr><td colspan="11" class="empty">등록된 제품이 없습니다.</td></tr>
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
                    <td class="right"><fmt:formatNumber value="${p.unitPrice}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${p.vat}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${p.shippingFee}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${p.totalAmount}" type="number"/></td>
                    <td>${p.storageArea}</td>
                    <td>
                        <c:if test="${not empty p.purchaseUrl}">
                            <a href="${p.purchaseUrl}" target="_blank">바로가기</a>
                        </c:if>
                    </td>
                    <td>${p.createdBy}</td>
                </tr>
            </c:forEach>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<%@ include file="../common/footer.jsp" %>
