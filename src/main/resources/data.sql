-- =====================================================================
--  GLOBIT SCM 샘플(초기) 데이터
--  - 앱이 켜질 때마다 실행되므로, 이미 있으면 다시 넣지 않도록
--    "WHERE NOT EXISTS" 로 중복을 막았습니다.
--  - 기본 관리자 계정은 비밀번호 암호화 때문에 Java 코드
--    (DataInitializer.java) 에서 자동으로 만듭니다.  ->  아이디 globitjn1 / 비번 1234 (권한: 관리자)
-- =====================================================================

-- ---------- 샘플 제품 (입출고/소모량 화면 확인용) ----------
INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'P-1001', '육각 볼트 M8', NULL, 'https://www.example.com/bolt', 500, 50, 3000, 3550, '기계부품', 'A-01', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'P-1001');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'P-1002', '평와셔 M8', NULL, 'https://www.example.com/washer', 100, 10, 3000, 3110, '기계부품', 'A-02', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'P-1002');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'P-1003', '스프링 와셔 M8', NULL, 'https://www.example.com/spring', 150, 15, 3000, 3165, '기계부품', 'A-03', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'P-1003');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'E-2001', 'LED 모듈 12V', NULL, 'https://www.example.com/led', 3000, 300, 3000, 6300, '전자부품', 'B-01', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'E-2001');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'E-2002', '저항 1kΩ (100개)', NULL, 'https://www.example.com/resistor', 2000, 200, 3000, 5200, '전자부품', 'B-02', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'E-2002');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'E-2003', '점퍼 케이블 세트', NULL, 'https://www.example.com/jumper', 4000, 400, 3000, 7400, '전자부품', 'B-03', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'E-2003');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'E-2004', '브레드보드', NULL, 'https://www.example.com/breadboard', 3500, 350, 3000, 6850, '전자부품', 'B-04', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'E-2004');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'C-3001', 'A4 복사용지 (1박스)', NULL, 'https://www.example.com/paper', 25000, 2500, 0, 27500, '소모품', 'C-01', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'C-3001');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'C-3002', '검정 볼펜 (12개)', NULL, 'https://www.example.com/pen', 6000, 600, 3000, 9600, '소모품', 'C-02', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'C-3002');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'C-3003', '면장갑 (10켤레)', NULL, 'https://www.example.com/glove', 5000, 500, 3000, 8500, '소모품', 'C-03', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'C-3003');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'C-3004', '청테이프', NULL, 'https://www.example.com/tape', 1500, 150, 3000, 4650, '소모품', 'C-04', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'C-3004');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'M-4001', '윤활유 1L', NULL, 'https://www.example.com/oil', 8000, 800, 3000, 11800, '기계부품', 'A-04', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'M-4001');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'M-4002', '베어링 608ZZ', NULL, 'https://www.example.com/bearing', 1200, 120, 3000, 4320, '기계부품', 'A-05', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'M-4002');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'E-2005', '12V 어댑터', NULL, 'https://www.example.com/adapter', 7000, 700, 3000, 10700, '전자부품', 'B-05', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'E-2005');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'C-3005', '물티슈 (10팩)', NULL, 'https://www.example.com/wipe', 9000, 900, 3000, 12900, '소모품', 'C-05', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'C-3005');

INSERT INTO product (part_no, name, photo_path, purchase_url, unit_price, vat, shipping_fee, total_amount, category, storage_area, created_by)
SELECT 'M-4003', '드릴 비트 세트', NULL, 'https://www.example.com/drill', 15000, 1500, 3000, 19500, '기계부품', 'A-06', 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM product WHERE part_no = 'M-4003');

-- ---------- 샘플 입출고 이력 (재고/소모량 확인용, 비어 있을 때만 한 번 넣음) ----------
-- P-1001 육각볼트: 입고 1000, 출고 200/150
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='P-1001'), 'IN', 1000, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history);
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='P-1001'), 'OUT', 200, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history WHERE type='OUT');
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='E-2001'), 'IN', 500, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history WHERE product_id=(SELECT id FROM product WHERE part_no='E-2001'));
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='E-2001'), 'OUT', 120, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history WHERE product_id=(SELECT id FROM product WHERE part_no='E-2001') AND type='OUT');
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='C-3001'), 'IN', 50, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history WHERE product_id=(SELECT id FROM product WHERE part_no='C-3001'));
INSERT INTO stock_history (product_id, type, quantity, created_by)
SELECT (SELECT id FROM product WHERE part_no='C-3001'), 'OUT', 10, 'globitjn1'
WHERE NOT EXISTS (SELECT 1 FROM stock_history WHERE product_id=(SELECT id FROM product WHERE part_no='C-3001') AND type='OUT');
