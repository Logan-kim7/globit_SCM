<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="../common/header.jsp" %>

<h2 class="page-title">${bom.title}</h2>
<p class="page-desc">
    작성자: <b>${not empty bom.createdByName ? bom.createdByName : bom.createdBy}</b>
    &nbsp;·&nbsp; 작성일:
    <c:if test="${not empty bom.createdAt}">${fn:replace(fn:substring(bom.createdAt, 0, 16), 'T', ' ')}</c:if>
</p>

<div class="btn-area">
    <a href="${cp}/bom/list" class="btn btn-sub">목록으로</a>
    <form method="post" action="${cp}/bom/copy" class="inline-form">
        <input type="hidden" name="id" value="${bom.id}">
        <button type="submit" class="btn btn-sub">이 BOM 복사</button>
    </form>
    <form method="post" action="${cp}/bom/delete" class="inline-form"
          onsubmit="return confirm('이 BOM 을 삭제할까요?');">
        <input type="hidden" name="id" value="${bom.id}">
        <button type="submit" class="btn btn-danger">BOM 삭제</button>
    </form>
</div>

<c:if test="${anyShortage}">
    <div class="alert-warn">⚠ 재고가 부족한 부품이 있습니다. 아래 빨간색 항목을 확인하세요. (구매요망)</div>
</c:if>

<!-- 개요(제목/설명) 수정 -->
<form method="post" action="${cp}/bom/update" class="form-box" style="max-width:none; margin-bottom:24px;">
    <input type="hidden" name="id" value="${bom.id}">
    <div class="form-row">
        <label>제목</label>
        <input type="text" name="title" value="${bom.title}" required>
    </div>
    <div class="form-row">
        <label>개요 (설명)</label>
        <textarea name="description" rows="4">${bom.description}</textarea>
    </div>
    <div class="btn-area" style="margin-bottom:0;">
        <button type="submit" class="btn btn-primary">개요 저장</button>
    </div>
</form>

<!-- 부품 추가 -->
<h3 class="section-title">부품 추가</h3>
<form method="post" action="${cp}/bom/item/add" class="search-bar" onsubmit="return checkPart();">
    <input type="hidden" name="bomId" value="${bom.id}">

    <!-- 부품 검색 콤보박스: 타이핑하면 아래 목록이 걸러지고, 클릭하면 선택된다 -->
    <label class="inline-label">부품 검색 및 필터</label>
    <div class="combo" id="partCombo">
        <input type="hidden" name="productId" id="productId">
        <input type="text" id="partSearch" class="combo-input" autocomplete="off"
               placeholder="부품번호 또는 제품명 입력"
               oninput="filterParts()" onfocus="openParts()">
        <div class="combo-list" id="partList" style="display:none;">
            <c:forEach var="p" items="${products}">
                <div class="combo-item"
                     data-id="${p.id}" data-unit="${p.unitPrice}" data-vat="${p.vat}"
                     data-search="${fn:toLowerCase(p.partNo)} ${fn:toLowerCase(p.name)}"
                     onclick="pickPart(this)"><c:out value="${p.partNo} - ${p.name}"/></div>
            </c:forEach>
            <div class="combo-empty" id="partEmpty" style="display:none;">검색 결과가 없습니다.</div>
        </div>
    </div>

    <label class="inline-label">수량</label>
    <input type="number" name="quantity" min="1" value="1" style="width:80px;">
    <label class="inline-label">배송비</label>
    <input type="number" name="shippingFee" min="0" value="0" style="width:100px;">
    <label class="inline-label">비고</label>
    <input type="text" name="remark" maxlength="500" placeholder="메모(선택)" style="width:200px;">
    <button type="submit" class="btn btn-primary">추가</button>
    <span id="addHint" class="small-msg"></span>
</form>

<!-- 부품 목록 -->
<table class="data-table">
    <thead>
    <tr>
        <th style="width:80px;">부품번호</th>
        <th style="min-width:150px;">제품명</th>
        <th style="min-width:90px;">카테고리</th>
        <th class="right" style="width:96px;">현재재고</th>
        <th class="right" style="width:76px;">필요수량</th>
        <th class="right">단가</th>
        <th class="right">부가세</th>
        <th class="right" style="width:84px;">배송비</th>
        <th class="right">금액</th>
        <th class="center" style="width:44px;">비고</th>
        <th>구매사이트</th>
        <th style="width:112px;">관리</th>
    </tr>
    </thead>
    <tbody>
    <c:choose>
        <c:when test="${empty items}">
            <tr><td colspan="12" class="empty">추가된 부품이 없습니다. 위에서 부품을 추가하세요.</td></tr>
        </c:when>
        <c:otherwise>
            <c:forEach var="it" items="${items}">
                <tr>
                    <td>${it.partNo}</td>
                    <td class="nowrap">${it.productName}</td>
                    <td class="nowrap">${it.category}</td>
                    <td class="right nowrap">
                        <c:choose>
                            <c:when test="${it.shortage}">
                                <span class="stock-low"><fmt:formatNumber value="${it.stock}" type="number"/></span>
                                <span class="badge badge-danger">재고부족</span>
                            </c:when>
                            <c:otherwise>
                                <fmt:formatNumber value="${it.stock}" type="number"/>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td class="right">
                        <input type="number" name="quantity" min="1" value="${it.quantity}"
                               id="qty-${it.id}" form="bif-${it.id}" class="cell-input right"
                               style="width:68px;"
                               data-id="${it.id}" data-unit="${it.unitPrice}" data-vat="${it.vat}"
                               oninput="onRowChange(${it.id})">
                    </td>
                    <td class="right"><fmt:formatNumber value="${it.unitPrice}" type="number"/></td>
                    <td class="right"><fmt:formatNumber value="${it.vat}" type="number"/></td>
                    <td class="right">
                        <input type="text" inputmode="numeric" name="shippingFee" value="${it.shippingFee}"
                               id="ship-${it.id}" form="bif-${it.id}" class="cell-input right no-spin"
                               style="width:84px;" oninput="onRowChange(${it.id})">
                    </td>
                    <td class="right" id="amt-${it.id}"><fmt:formatNumber value="${it.lineAmount}" type="number"/></td>
                    <td class="center">
                        <button type="button" class="icon-btn ${not empty it.remark ? 'has-note' : ''}"
                                data-id="${it.id}" data-remark="<c:out value='${it.remark}'/>"
                                title="비고 보기/편집" onclick="openRemark(this)">
                            <svg width="17" height="17" viewBox="0 0 24 24" fill="none"
                                 stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                                <path d="M4 4h13l3 3v13H4z"/><path d="M8 9h8M8 13h8M8 17h5"/>
                            </svg>
                        </button>
                    </td>
                    <td>
                        <c:if test="${not empty it.purchaseUrl}">
                            <a href="${it.purchaseUrl}" target="_blank">바로가기</a>
                        </c:if>
                    </td>
                    <td>
                        <div class="row-actions">
                            <%-- 수량/배송비 입력이 form 속성으로 이 폼에 연결된다 --%>
                            <form id="bif-${it.id}" method="post" action="${cp}/bom/item/update" class="inline-form">
                                <input type="hidden" name="id" value="${it.id}">
                                <button type="submit" id="save-${it.id}" class="btn btn-sub btn-sm">수정</button>
                            </form>
                            <form method="post" action="${cp}/bom/item/delete" class="inline-form"
                                  onsubmit="return confirm('이 부품을 BOM 에서 삭제할까요?');">
                                <input type="hidden" name="id" value="${it.id}">
                                <button type="submit" class="btn btn-danger btn-sm">삭제</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            <tr class="total-row">
                <td colspan="8" class="right"><b>총 금액</b></td>
                <td class="right"><b id="grandTotal"><fmt:formatNumber value="${totalAmount}" type="number"/></b></td>
                <td colspan="3"></td>
            </tr>
        </c:otherwise>
    </c:choose>
    </tbody>
</table>

<!-- 비고 팝업 -->
<div id="remarkModal" class="modal-overlay" style="display:none;">
    <div class="modal-box">
        <h3 class="section-title" style="margin-top:0;">비고</h3>
        <form method="post" action="${cp}/bom/item/remark">
            <input type="hidden" name="id" id="remarkItemId">
            <textarea name="remark" id="remarkText" rows="6" style="width:100%;"
                      placeholder="이 부품에 대한 메모를 입력하세요."></textarea>
            <div class="btn-area" style="margin:12px 0 0;">
                <button type="submit" class="btn btn-primary">저장</button>
                <button type="button" class="btn btn-sub" onclick="closeRemark()">닫기</button>
            </div>
        </form>
    </div>
</div>

<script>
    // 숫자만 추출
    function num(v) { return Number(String(v).replace(/[^0-9.-]/g, "")) || 0; }

    // ---- 행 수정: 금액 실시간 계산 + '수정' 버튼 강조 ----
    function onRowChange(id) {
        var qi = document.getElementById("qty-" + id);
        var q = num(qi.value);
        var s = num(document.getElementById("ship-" + id).value);
        var unit = num(qi.dataset.unit), vat = num(qi.dataset.vat);
        var amt = (unit + vat) * q + s;
        document.getElementById("amt-" + id).textContent = amt.toLocaleString("ko-KR");
        var btn = document.getElementById("save-" + id);
        btn.classList.remove("btn-sub");
        btn.classList.add("btn-danger");
        btn.textContent = "수정 저장";
        recalcTotal();
    }

    // 총 금액 실시간 재계산
    function recalcTotal() {
        var total = 0;
        document.querySelectorAll('input[id^="qty-"]').forEach(function (qi) {
            var id = qi.dataset.id;
            var q = num(qi.value);
            var s = num(document.getElementById("ship-" + id).value);
            total += (num(qi.dataset.unit) + num(qi.dataset.vat)) * q + s;
        });
        var gt = document.getElementById("grandTotal");
        if (gt) gt.textContent = total.toLocaleString("ko-KR");
    }

    // ---- 비고 팝업 ----
    function openRemark(btn) {
        document.getElementById("remarkItemId").value = btn.getAttribute("data-id");
        document.getElementById("remarkText").value = btn.getAttribute("data-remark") || "";
        document.getElementById("remarkModal").style.display = "flex";
    }
    function closeRemark() {
        document.getElementById("remarkModal").style.display = "none";
    }

    // ---- 부품 검색 콤보박스 ----
    function openParts() {
        document.getElementById("partList").style.display = "block";
        filterParts();
    }

    // 입력한 검색어로 목록을 거른다. (검색어를 바꾸면 기존 선택은 초기화)
    function filterParts() {
        var kw = document.getElementById("partSearch").value.trim().toLowerCase();
        document.getElementById("productId").value = "";   // 다시 고르도록 초기화
        document.getElementById("addHint").textContent = "";
        var items = document.querySelectorAll("#partList .combo-item");
        var shown = 0;
        items.forEach(function (el) {
            var hay = el.getAttribute("data-search") || "";
            var match = (kw === "" || hay.indexOf(kw) >= 0);
            el.style.display = match ? "block" : "none";
            if (match) shown++;
        });
        document.getElementById("partEmpty").style.display = (shown === 0) ? "block" : "none";
    }

    // 목록에서 하나를 클릭하면 선택 처리 + 단가/부가세 미리보기
    function pickPart(el) {
        document.getElementById("productId").value = el.getAttribute("data-id");
        document.getElementById("partSearch").value = el.textContent;
        document.getElementById("partList").style.display = "none";
        var unit = Number(el.getAttribute("data-unit")) || 0;
        var vat = Number(el.getAttribute("data-vat")) || 0;
        document.getElementById("addHint").textContent =
            "단가 " + unit.toLocaleString("ko-KR") + " / 부가세 " + vat.toLocaleString("ko-KR") + " (자동 입력됩니다)";
    }

    // 추가 전에 부품을 골랐는지 확인
    function checkPart() {
        if (!document.getElementById("productId").value) {
            alert("부품을 검색해서 선택하세요.");
            document.getElementById("partSearch").focus();
            return false;
        }
        return true;
    }

    // 콤보박스 바깥을 클릭하면 목록을 닫는다.
    document.addEventListener("click", function (e) {
        var combo = document.getElementById("partCombo");
        if (combo && !combo.contains(e.target)) {
            document.getElementById("partList").style.display = "none";
        }
    });
</script>

<%@ include file="../common/footer.jsp" %>
