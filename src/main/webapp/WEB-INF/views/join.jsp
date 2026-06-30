<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${companyName} SCM 회원가입</title>
    <link rel="stylesheet" href="${cp}/css/style.css">
</head>
<body class="auth-body">

<div class="auth-box auth-box-wide">
    <h1 class="auth-logo">${companyName}</h1>
    <p class="auth-sub">${officeName} 회원가입</p>

    <c:if test="${not empty error}">
        <p class="msg-error">${error}</p>
    </c:if>

    <form method="post" action="${cp}/join" onsubmit="return checkBeforeSubmit();">
        <div class="form-row">
            <label>아이디 <span class="req">*</span></label>
            <div class="inline">
                <input type="text" id="username" name="username" required>
                <button type="button" class="btn btn-sub" onclick="checkUsername()">중복확인</button>
            </div>
            <span id="username-msg" class="small-msg"></span>
        </div>

        <div class="form-row">
            <label>비밀번호 <span class="req">*</span></label>
            <input type="password" name="password" required>
        </div>

        <div class="form-row">
            <label>이름 <span class="req">*</span></label>
            <input type="text" name="name" required placeholder="실명(사원 이름)">
        </div>

        <div class="form-row">
            <label>사원번호</label>
            <input type="text" name="empNo">
        </div>

        <div class="form-row">
            <label>전화번호</label>
            <input type="text" name="phone" placeholder="010-0000-0000">
        </div>

        <div class="form-row">
            <label>주소</label>
            <input type="text" name="address">
        </div>

        <div class="form-row">
            <label>직위</label>
            <input type="text" name="position" placeholder="예) 사원, 대리, 과장">
        </div>

        <div class="form-row">
            <label>직책</label>
            <input type="text" name="duty" placeholder="예) 팀원, 팀장">
        </div>

        <div class="form-row">
            <label>소속</label>
            <input type="text" name="dept" placeholder="예) ${officeName}">
        </div>

        <button type="submit" class="btn btn-primary btn-block">가입하기</button>
    </form>

    <p class="auth-foot">
        이미 계정이 있으신가요? <a href="${cp}/login">로그인</a>
    </p>
</div>

<script>
    var contextPath = "${cp}";
    // 아이디 중복확인을 했는지 여부 (한 번이라도 통과하면 true)
    var usernameChecked = false;

    function checkUsername() {
        var username = document.getElementById("username").value.trim();
        var msg = document.getElementById("username-msg");
        if (username === "") {
            msg.textContent = "아이디를 입력하세요.";
            msg.className = "small-msg msg-error";
            return;
        }
        // 서버에 중복확인 요청 (true = 사용 가능)
        fetch(contextPath + "/join/check?username=" + encodeURIComponent(username))
            .then(function (res) { return res.json(); })
            .then(function (available) {
                if (available) {
                    msg.textContent = "사용 가능한 아이디입니다.";
                    msg.className = "small-msg msg-ok";
                    usernameChecked = true;
                } else {
                    msg.textContent = "이미 사용 중인 아이디입니다.";
                    msg.className = "small-msg msg-error";
                    usernameChecked = false;
                }
            });
    }

    function checkBeforeSubmit() {
        if (!usernameChecked) {
            alert("아이디 중복확인을 해주세요.");
            return false;
        }
        return true;
    }
</script>

</body>
</html>
