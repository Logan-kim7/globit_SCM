<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${companyName} SCM 로그인</title>
    <link rel="stylesheet" href="${cp}/css/style.css">
</head>
<body class="auth-body">

<div class="auth-box">
    <h1 class="auth-logo">${companyName}</h1>
    <p class="auth-sub">${officeName} 자재관리(SCM) 시스템</p>

    <%-- 회원가입 완료 메시지 --%>
    <c:if test="${joined}">
        <p class="msg-ok">회원가입이 완료되었습니다. 로그인 해주세요.</p>
    </c:if>

    <%-- 로그인 실패 메시지 --%>
    <c:if test="${not empty error}">
        <p class="msg-error">${error}</p>
    </c:if>

    <form method="post" action="${cp}/login">
        <div class="form-row">
            <label>아이디</label>
            <input type="text" name="username" required autofocus>
        </div>
        <div class="form-row">
            <label>비밀번호</label>
            <input type="password" name="password" required>
        </div>
        <button type="submit" class="btn btn-primary btn-block">로그인</button>
    </form>

    <p class="auth-foot">
        계정이 없으신가요? <a href="${cp}/join">회원가입</a>
    </p>
</div>

</body>
</html>
