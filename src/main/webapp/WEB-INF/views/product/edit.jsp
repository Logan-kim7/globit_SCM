<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">제품 수정</h2>
<p class="page-desc">제품 정보를 수정합니다. (<span class="req">*</span> 표시는 필수)</p>

<form method="post" action="${cp}/product/edit" enctype="multipart/form-data" class="form-box">
    <input type="hidden" name="id" value="${product.id}">

    <div class="form-row">
        <label>부품번호 <span class="req">*</span></label>
        <input type="text" name="partNo" value="${product.partNo}" required>
    </div>

    <div class="form-row">
        <label>제품명 <span class="req">*</span></label>
        <input type="text" name="name" value="${product.name}" required>
    </div>

    <div class="form-row">
        <label>현재 사진</label>
        <c:choose>
            <c:when test="${not empty product.photoPath}">
                <div><img src="${cp}/upload/${product.photoPath}" alt="현재 사진" class="thumb" style="width:80px;height:80px;"></div>
            </c:when>
            <c:otherwise>
                <span class="no-photo">등록된 사진 없음</span>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="form-row">
        <label>사진 변경 (선택)</label>
        <input type="file" name="photo" accept="image/*">
        <span class="small-msg">새 파일을 올리면 기존 사진이 교체됩니다. 비워두면 그대로 유지됩니다.</span>
    </div>

    <div class="form-row">
        <label>구매 사이트</label>
        <input type="text" name="purchaseUrl" value="${product.purchaseUrl}" placeholder="https://...">
    </div>

    <div class="form-row">
        <label>카테고리</label>
        <input type="text" name="category" value="${product.category}" placeholder="예) 전자부품, 기계부품, 소모품">
    </div>

    <div class="form-row">
        <label>단가</label>
        <input type="number" name="unitPrice" value="${product.unitPrice}" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>부가세</label>
        <input type="number" name="vat" value="${product.vat}" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>배송비</label>
        <input type="number" name="shippingFee" value="${product.shippingFee}" min="0" oninput="calcTotal()">
    </div>

    <div class="form-row">
        <label>금액 (자동 계산)</label>
        <input type="text" id="totalAmount" value="${product.totalAmount}" readonly class="readonly">
        <span class="small-msg">= 단가 + 부가세 + 배송비</span>
    </div>

    <div class="form-row">
        <label>보관 구역</label>
        <input type="text" name="storageArea" value="${product.storageArea}" placeholder="예) A-01">
    </div>

    <div class="form-row">
        <label>최저 유지량</label>
        <input type="number" name="minStock" value="${product.minStock}" min="0">
        <span class="small-msg">재고가 이 수치보다 적으면 목록에서 “구매요망”으로 표시됩니다. (0이면 사용 안 함)</span>
    </div>

    <div class="btn-area">
        <button type="submit" class="btn btn-primary">수정 저장</button>
        <a href="${cp}/product/list" class="btn btn-sub">목록으로</a>
    </div>
</form>

<script>
    function calcTotal() {
        var unitPrice = Number(document.getElementsByName("unitPrice")[0].value) || 0;
        var vat = Number(document.getElementsByName("vat")[0].value) || 0;
        var shippingFee = Number(document.getElementsByName("shippingFee")[0].value) || 0;
        document.getElementById("totalAmount").value = unitPrice + vat + shippingFee;
    }
</script>

<%@ include file="../common/footer.jsp" %>
