<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">내 정보 수정</h2>
<p class="page-desc">내 프로필 정보와 비밀번호를 변경할 수 있습니다.</p>

<c:if test="${param.updated == '1'}"><p class="msg-ok">내 정보가 저장되었습니다.</p></c:if>
<c:if test="${param.pwok == '1'}"><p class="msg-ok">비밀번호가 변경되었습니다.</p></c:if>
<c:if test="${param.pwerr == '1'}"><p class="msg-error">현재 비밀번호가 올바르지 않습니다.</p></c:if>

<!-- 프로필 -->
<form method="post" action="${cp}/my/update" class="form-box">
    <div class="form-row">
        <label>아이디</label>
        <input type="text" value="${member.username}" readonly class="readonly">
    </div>
    <div class="form-row">
        <label>사원번호</label>
        <input type="text" value="${member.empNo}" readonly class="readonly">
        <span class="small-msg">사원번호는 관리자에게 문의하세요.</span>
    </div>
    <div class="form-row">
        <label>이름</label>
        <input type="text" name="name" value="${member.name}" placeholder="실명(사원 이름)">
    </div>
    <div class="form-row">
        <label>전화번호</label>
        <input type="text" name="phone" value="${member.phone}" placeholder="010-0000-0000">
    </div>
    <div class="form-row">
        <label>주소</label>
        <input type="text" name="address" value="${member.address}">
    </div>
    <div class="form-row">
        <label>직위</label>
        <input type="text" name="position" value="${member.position}" placeholder="예) 사원, 대리, 과장">
    </div>
    <div class="form-row">
        <label>직책</label>
        <input type="text" name="duty" value="${member.duty}" placeholder="예) 팀원, 팀장">
    </div>
    <div class="form-row">
        <label>소속</label>
        <input type="text" name="dept" value="${member.dept}">
    </div>
    <div class="btn-area">
        <button type="submit" class="btn btn-primary">정보 저장</button>
    </div>
</form>

<!-- 비밀번호 변경 -->
<h3 class="section-title">비밀번호 변경</h3>
<form method="post" action="${cp}/my/password" class="form-box">
    <div class="form-row">
        <label>현재 비밀번호 <span class="req">*</span></label>
        <input type="password" name="currentPassword" required>
    </div>
    <div class="form-row">
        <label>새 비밀번호 <span class="req">*</span></label>
        <input type="password" name="newPassword" required>
    </div>
    <div class="btn-area">
        <button type="submit" class="btn btn-primary">비밀번호 변경</button>
    </div>
</form>

<%@ include file="../common/footer.jsp" %>
