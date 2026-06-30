package com.globit.scm.domain;

/**
 * 입출고 목록 화면의 한 줄(행)에 보여줄 정보.
 * 여러 테이블을 합쳐서 계산한 결과라서 별도 VO로 만들었다.
 *
 * 컬럼: 부품번호 · 제품명 · 재고 · 최근(입고/출고) · 수치
 */
public class StockRow {

    private Long productId;     // 제품 id (아코디언 상세조회에 사용)
    private String partNo;      // 부품번호
    private String name;        // 제품명
    private String category;    // 카테고리
    private int stock;          // 현재 재고 (입고합 - 출고합)
    private String lastType;    // 가장 최근 이력 종류 (IN / OUT / null)
    private int lastQuantity;   // 가장 최근 이력 수량

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getPartNo() {
        return partNo;
    }

    public void setPartNo(String partNo) {
        this.partNo = partNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getLastType() {
        return lastType;
    }

    public void setLastType(String lastType) {
        this.lastType = lastType;
    }

    /** 화면 표시용 라벨 (최근 이력이 없으면 "-") */
    public String getLastTypeLabel() {
        if (lastType == null) {
            return "-";
        }
        return "IN".equals(lastType) ? "입고" : "출고";
    }

    public int getLastQuantity() {
        return lastQuantity;
    }

    public void setLastQuantity(int lastQuantity) {
        this.lastQuantity = lastQuantity;
    }
}
