<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">제품 등록</h2>
<p class="page-desc">새 제품 정보를 입력합니다. (<span class="req">*</span> 표시는 필수)</p>

<%-- 사진 업로드가 있으므로 enctype 을 multipart/form-data 로 한다 --%>
<form method="post" action="${cp}/product/register" enctype="multipart/form-data" class="form-box">

    <div class="form-row">
        <label>부품번호 <span class="req">*</span></label>
        <input type="text" name="partNo" required>
    </div>

    <div class="form-row">
        <label>제품명 <span class="req">*</span></label>
        <input type="text" name="name" required>
    </div>

    <div class="form-row">
        <label>사진</label>
        <input type="file" name="photo" accept="image/*">
    </div>

    <div class="form-row">
        <label>구매 사이트</label>
        <input type="text" name="purchaseUrl" placeholder="https://...">
    </div>

    <div class="form-row">
        <label>카테고리</label>
        <input type="text" name="category" placeholder="예) 전자부품, 기계부품, 소모품">
    </div>

    <div class="form-row">
        <label>단가</label>
        <input type="number" name="unitPrice" value="0" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>부가세</label>
        <input type="number" name="vat" value="0" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>배송비</label>
        <input type="number" name="shippingFee" value="0" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>금액 (자동 계산)</label>
        <%-- 합계는 화면에서 자동 계산해서 보여준다. 서버에서도 다시 계산하므로 읽기전용. --%>
        <input type="text" id="totalAmount" value="0" readonly class="readonly">
        <span class="small-msg">= 단가 + 부가세 + 배송비</span>
    </div>

    <div class="form-row">
        <label>보관 구역</label>
        <input type="text" name="storageArea" placeholder="예) A-01">
    </div>

    <div class="form-row">
        <label>최저 유지량</label>
        <input type="number" name="minStock" value="0" min="0">
        <span class="small-msg">재고가 이 수치보다 적으면 목록에서 “구매요망”으로 표시됩니다. (0이면 사용 안 함)</span>
    </div>

    <div class="btn-area">
        <button type="submit" class="btn btn-primary">등록하기</button>
        <a href="${cp}/product/list" class="btn btn-sub">목록으로</a>
    </div>
</form>

<script>
    // 단가 + 부가세 + 배송비 를 더해서 금액 칸에 보여준다.
    function calcTotal() {
        var unitPrice = Number(document.getElementsByName("unitPrice")[0].value) || 0;
        var vat = Number(document.getElementsByName("vat")[0].value) || 0;
        var shippingFee = Number(document.getElementsByName("shippingFee")[0].value) || 0;
        document.getElementById("totalAmount").value = unitPrice + vat + shippingFee;
    }
</script>

<%@ include file="../common/footer.jsp" %>
