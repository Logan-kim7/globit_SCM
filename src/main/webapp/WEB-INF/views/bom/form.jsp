<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">BOM 만들기</h2>
<p class="page-desc">제목과 개요를 입력하면 BOM 이 생성되고, 다음 화면에서 부품을 추가할 수 있습니다.</p>

<form method="post" action="${cp}/bom/create" class="form-box">
    <div class="form-row">
        <label>제목 <span class="req">*</span></label>
        <input type="text" name="title" required placeholder="예) 펌프 조립 세트 BOM">
    </div>

    <div class="form-row">
        <label>개요 (설명)</label>
        <textarea name="description" rows="5" placeholder="이 BOM 의 용도/구성/비고 등을 자유롭게 작성하세요."></textarea>
    </div>

    <div class="btn-area">
        <button type="submit" class="btn btn-primary">생성하고 부품 추가</button>
        <a href="${cp}/bom/list" class="btn btn-sub">목록으로</a>
    </div>
</form>

<%@ include file="../common/footer.jsp" %>
