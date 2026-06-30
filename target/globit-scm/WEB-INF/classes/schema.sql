-- =====================================================================
--  GLOBIT SCM 테이블 생성 스크립트
--  앱이 켜질 때마다 실행됩니다. (이미 있으면 그대로 둠)
--  ※ H2 기준 문법입니다. MySQL 로 옮길 때는 IDENTITY -> AUTO_INCREMENT 등으로 조정하세요.
-- =====================================================================

-- 회원 (사원) 테이블
CREATE TABLE IF NOT EXISTS member (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,           -- 내부 식별자
    username    VARCHAR(50)  NOT NULL UNIQUE,                -- 로그인 아이디
    password    VARCHAR(200) NOT NULL,                       -- 비밀번호(BCrypt 암호화 저장)
    emp_no      VARCHAR(50),                                 -- 사원번호
    phone       VARCHAR(50),                                 -- 전화번호
    address     VARCHAR(300),                                -- 주소
    position    VARCHAR(50),                                 -- 직위 (예: 사원, 대리, 과장)
    duty        VARCHAR(50),                                 -- 직책 (예: 팀원, 팀장)
    dept        VARCHAR(100),                                -- 소속 (부서)
    role        VARCHAR(20) DEFAULT 'USER',                  -- 권한 : 'ADMIN'(관리자) / 'USER'(일반사용자)
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP          -- 가입일시
);

-- 제품 테이블
CREATE TABLE IF NOT EXISTS product (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    part_no       VARCHAR(100) NOT NULL,                     -- 부품번호
    name          VARCHAR(200) NOT NULL,                     -- 제품명
    photo_path    VARCHAR(300),                              -- 사진 파일 경로(파일명)
    purchase_url  VARCHAR(500),                              -- 구매 사이트 주소
    unit_price    INT DEFAULT 0,                             -- 단가
    vat           INT DEFAULT 0,                             -- 부가세
    shipping_fee  INT DEFAULT 0,                             -- 배송비
    total_amount  INT DEFAULT 0,                             -- 금액(단가+부가세+배송비)
    category      VARCHAR(100),                              -- 카테고리(입출고 분류용)
    storage_area  VARCHAR(100),                              -- 보관 구역
    created_by    VARCHAR(50),                               -- 작성인(아이디)
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP        -- 작성일
);

-- 입출고 이력 테이블
CREATE TABLE IF NOT EXISTS stock_history (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id  BIGINT NOT NULL,                             -- 제품 id (product.id)
    type        VARCHAR(10) NOT NULL,                        -- 'IN'=입고, 'OUT'=출고
    quantity    INT NOT NULL,                                -- 수량(수치)
    created_by  VARCHAR(50),                                 -- 처리한 사람(아이디)
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP          -- 처리 일시
);

-- 활동 로그 테이블 (관리자 페이지에서 조회)
--  누가(username) / 무엇을(action) / 자세히(detail) / 언제(created_at) 했는지 기록
CREATE TABLE IF NOT EXISTS activity_log (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50),                                 -- 행동한 사람(아이디)
    action      VARCHAR(50),                                 -- 행동 종류 (로그인, 제품등록, 입고, 출고, 권한변경 등)
    detail      VARCHAR(500),                                -- 상세 설명
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP          -- 발생 일시
);
