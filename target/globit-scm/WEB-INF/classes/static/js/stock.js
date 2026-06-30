// =====================================================================
//  입출고 화면 동작 (아코디언)
//  - 행을 클릭하면 그 제품의 재고/최근이력을 펼친다.
//  - 다른 행을 클릭하면 기존 것은 닫고 새 것을 펼친다.
//  - 표 바깥(빈 곳)을 클릭하면 모두 닫힌다.
// =====================================================================

// 현재 펼쳐져 있는 제품 id (없으면 null)
var openedProductId = null;

document.addEventListener("DOMContentLoaded", function () {

    // 모든 제품 행에 클릭 이벤트 연결
    var rows = document.querySelectorAll(".stock-row");
    rows.forEach(function (row) {
        row.addEventListener("click", function (event) {
            event.stopPropagation(); // 바깥클릭 닫기와 겹치지 않게
            var productId = row.getAttribute("data-product-id");
            toggleDetail(productId);
        });
    });

    // 빈 화면(문서 전체) 클릭 시 모두 닫기
    document.addEventListener("click", function () {
        closeAll();
    });

    // 펼쳐진 상세 영역 안을 클릭했을 때는 닫히지 않도록
    var details = document.querySelectorAll(".detail-row");
    details.forEach(function (d) {
        d.addEventListener("click", function (event) {
            event.stopPropagation();
        });
    });
});

// 특정 제품의 상세를 펼치거나 접는다.
function toggleDetail(productId) {
    // 이미 열려있는 걸 또 누르면 닫는다.
    if (openedProductId === productId) {
        closeAll();
        return;
    }

    // 다른 게 열려있으면 먼저 닫는다.
    closeAll();

    // 상세 데이터를 서버에서 가져온다.
    fetch(contextPath + "/stock/detail?productId=" + productId)
        .then(function (res) { return res.json(); })
        .then(function (data) {
            renderDetail(productId, data);
            document.getElementById("detail-" + productId).style.display = "";
            openedProductId = productId;
        });
}

// 모든 아코디언을 닫는다.
function closeAll() {
    var detailRows = document.querySelectorAll(".detail-row");
    detailRows.forEach(function (d) {
        d.style.display = "none";
    });
    openedProductId = null;
}

// 상세 영역 내용을 그린다. (현재 재고 + 입출고 등록 + 최근 이력)
function renderDetail(productId, data) {
    var html = "";

    // 현재 재고
    html += '<div class="detail-stock">현재 재고 : <b>' + numberFormat(data.stock) + '</b></div>';

    // 입고/출고 등록 폼
    html += '<form class="move-form" method="post" action="' + contextPath + '/stock/move">';
    html += '  <input type="hidden" name="productId" value="' + productId + '">';
    html += '  <select name="type">';
    html += '    <option value="IN">입고</option>';
    html += '    <option value="OUT">출고</option>';
    html += '  </select>';
    html += '  <input type="number" name="quantity" min="1" value="1" required>';
    html += '  <button type="submit" class="btn btn-primary btn-sm">등록</button>';
    html += '</form>';

    // 최근 이력
    html += '<div class="detail-history-title">최근 입출고 이력</div>';
    if (!data.histories || data.histories.length === 0) {
        html += '<div class="empty-small">이력이 없습니다.</div>';
    } else {
        html += '<table class="history-table">';
        html += '<thead><tr><th>구분</th><th>수량</th><th>작성자</th><th>작성시간</th></tr></thead><tbody>';
        data.histories.forEach(function (h) {
            var badge = (h.type === "IN")
                ? '<span class="badge badge-in">입고</span>'
                : '<span class="badge badge-out">출고</span>';
            html += '<tr>';
            html += '  <td>' + badge + '</td>';
            html += '  <td class="right">' + numberFormat(h.quantity) + '</td>';
            html += '  <td>' + (h.createdBy || '-') + '</td>';
            html += '  <td>' + formatDateTime(h.createdAt) + '</td>';
            html += '</tr>';
        });
        html += '</tbody></table>';
    }

    document.getElementById("detail-content-" + productId).innerHTML = html;
}

// 숫자에 천단위 콤마 (예: 1000 -> 1,000)
function numberFormat(num) {
    if (num === null || num === undefined) return "0";
    return Number(num).toLocaleString("ko-KR");
}

// 날짜시간 보기 좋게 (예: 2026-06-02T13:45:12 -> 2026-06-02 13:45)
function formatDateTime(value) {
    if (!value) return "-";
    // 서버에서 "2026-06-02T13:45:12" 형태의 문자열로 온다.
    var s = String(value).replace("T", " ");
    // 초 이하는 잘라서 분까지만 표시
    if (s.length >= 16) {
        return s.substring(0, 16);
    }
    return s;
}
