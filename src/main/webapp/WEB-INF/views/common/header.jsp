<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 모든 화면 위쪽에 공통으로 들어가는 부분 (상단바 + 메뉴) --%>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${companyName} SCM - ${officeName}</title>
    <link rel="stylesheet" href="${cp}/css/style.css">
</head>
<body>

<!-- 상단바 -->
<header class="topbar">
    <div class="brand">
        <span class="logo">${companyName}</span>
        <span class="office">${officeName} 자재관리(SCM)</span>
    </div>

    <nav class="menu">
        <a href="${cp}/">홈</a>
        <a href="${cp}/product/register">제품등록</a>
        <a href="${cp}/product/list">제품목록</a>
        <a href="${cp}/stock/list">입출고</a>
        <a href="${cp}/bom/list">BOM</a>
        <a href="${cp}/consumption/stats">소모량</a>
        <c:if test="${sessionScope.loginMember.admin}">
            <a href="${cp}/admin/members">회원관리</a>
            <a href="${cp}/admin/logs">활동로그</a>
        </c:if>
    </nav>

    <div class="user">
        <c:if test="${not empty sessionScope.loginMember}">
            <span class="username">${sessionScope.loginMember.username} 님</span>
            <a class="logout-btn" href="${cp}/help">도움말</a>
            <a class="logout-btn" href="${cp}/my">내정보</a>
            <a class="logout-btn" href="${cp}/logout">로그아웃</a>
        </c:if>
    </div>
</header>

<!-- 본문 시작 -->
<main class="container">
