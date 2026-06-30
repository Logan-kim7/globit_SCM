<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="cp" value="${pageContext.request.contextPath}" />
<%@ include file="common/header.jsp" %>

<h2 class="page-title">도움말</h2>
<p class="page-desc">${companyName} ${officeName} 자재관리(SCM) 시스템 사용 안내입니다. 메뉴별 사용 방법을 확인하세요.</p>

<div class="help-box">
    <h3 class="section-title">시작하기 / 로그인</h3>
    <ul>
        <li>아이디와 비밀번호로 로그인합니다. 계정이 없으면 <b>회원가입</b>에서 만들 수 있습니다.</li>
        <li>회원가입 시 <b>아이디 중복확인</b>을 먼저 해야 가입됩니다. <b>이름(실명)</b>을 입력하면 작성자 표시에 사용됩니다.</li>
        <li>오른쪽 위 <b>내정보</b>에서 이름·연락처 등 프로필과 <b>비밀번호</b>를 변경할 수 있습니다.</li>
    </ul>

    <h3 class="section-title">제품 등록 / 목록</h3>
    <ul>
        <li><b>제품등록</b>: 부품번호·제품명·사진·단가·부가세·배송비·카테고리·보관구역·<b>최저 유지량</b>을 입력합니다. 금액은 자동 계산됩니다.</li>
        <li><b>제품목록</b>: 카테고리 선택과 검색(부품번호/제품명)으로 거를 수 있습니다.</li>
        <li>각 제품의 <b>현재 재고</b>가 표시되며, 재고가 <b>최저 유지량</b>보다 적으면 빨간색과 함께 <b>“구매요망”</b>이 나타납니다.</li>
        <li>각 행의 <b>수정 / 삭제</b> 버튼으로 제품을 고치거나 지울 수 있습니다. (삭제 시 해당 제품의 입출고 이력도 함께 삭제)</li>
    </ul>

    <h3 class="section-title">입출고 / 재고</h3>
    <ul>
        <li><b>입출고</b> 화면에서 제품 행을 클릭하면 현재 재고와 최근 이력이 펼쳐집니다.</li>
        <li>입고/출고 종류와 <b>수량</b>, <b>비고(사유)</b>를 입력하고 <b>등록</b>하면 재고가 자동으로 반영됩니다.</li>
        <li>이력의 <b>삭제</b> 버튼으로 잘못 입력한 내역을 지울 수 있고, 지우면 재고가 다시 계산됩니다.</li>
        <li>작성자는 회원 <b>이름</b>으로 표시됩니다(이름이 없으면 아이디).</li>
    </ul>

    <h3 class="section-title">BOM (자재명세서)</h3>
    <ul>
        <li><b>BOM 만들기</b>: 제목과 <b>개요(설명)</b>를 작성해 BOM을 생성합니다.</li>
        <li>상세 화면에서 <b>부품 검색</b>으로 부품을 찾아 선택하고 <b>수량·배송비·비고</b>를 입력해 추가합니다. <b>단가·부가세는 제품 정보에서 자동 입력</b>됩니다.</li>
        <li>각 부품의 현재 재고가 표시되며, 필요 수량이 재고보다 많으면 <b>“재고부족”</b> 경고가 나타납니다.</li>
        <li>부품의 <b>구매사이트 바로가기</b>, 행별 <b>삭제</b>, 맨 아래 <b>총 금액</b> 합계를 제공합니다.</li>
        <li><b>복사</b> 버튼으로 기존 BOM을 통째로 복제해 새 BOM을 빠르게 만들 수 있습니다.</li>
    </ul>

    <h3 class="section-title">소모량 통계</h3>
    <ul>
        <li>출고(소모) 수량을 <b>일간/월간/년간</b>, <b>전체/부품별</b>로 집계해서 봅니다.</li>
    </ul>

    <h3 class="section-title">관리자 기능 (관리자 전용)</h3>
    <ul>
        <li><b>회원관리</b>: 회원의 <b>이름</b>과 <b>권한(관리자/일반사용자)</b>을 변경합니다.</li>
        <li><b>활동로그</b>: 로그인·등록·입출고·삭제 등 주요 활동 기록을 최신순으로 확인합니다.</li>
    </ul>

    <h3 class="section-title">문의</h3>
    <ul>
        <li>시스템 설치·계정·오류 등은 시스템 관리자에게 문의하세요.</li>
    </ul>
</div>

<%@ include file="common/footer.jsp" %>
