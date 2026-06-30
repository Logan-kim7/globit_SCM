<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">메인</h2>
<p class="page-desc">${companyName} ${officeName} 자재관리(SCM) 시스템입니다. 아래 메뉴를 선택하세요.</p>

<div class="home-cards">
    <a class="home-card" href="${cp}/product/register">
        <div class="home-card-title">제품 등록</div>
        <div class="home-card-desc">새 제품을 등록합니다.</div>
    </a>
    <a class="home-card" href="${cp}/product/list">
        <div class="home-card-title">제품 목록</div>
        <div class="home-card-desc">등록된 제품을 확인합니다.</div>
    </a>
    <a class="home-card" href="${cp}/stock/list">
        <div class="home-card-title">입출고 / 재고</div>
        <div class="home-card-desc">재고를 확인하고 입고/출고를 처리합니다.</div>
    </a>
    <a class="home-card" href="${cp}/bom/list">
        <div class="home-card-title">BOM 관리</div>
        <div class="home-card-desc">자재명세서(BOM)를 만들고 관리합니다.</div>
    </a>
    <a class="home-card" href="${cp}/consumption/stats">
        <div class="home-card-title">소모량 통계</div>
        <div class="home-card-desc">일간·월간·년간 소모량을 봅니다.</div>
    </a>
    <c:if test="${sessionScope.loginMember.admin}">
        <a class="home-card" href="${cp}/admin/members">
            <div class="home-card-title">회원 권한 관리</div>
            <div class="home-card-desc">회원의 권한을 관리합니다. (관리자 전용)</div>
        </a>
        <a class="home-card" href="${cp}/admin/logs">
            <div class="home-card-title">활동 로그</div>
            <div class="home-card-desc">시스템 활동 내역을 확인합니다. (관리자 전용)</div>
        </a>
    </c:if>
</div>

<%@ include file="../common/footer.jsp" %>
