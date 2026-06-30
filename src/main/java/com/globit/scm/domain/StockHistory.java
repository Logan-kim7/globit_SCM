package com.globit.scm.domain;

import java.time.LocalDateTime;

/**
 * 입출고 이력 VO.
 * DB의 stock_history 테이블 한 행과 1:1로 대응된다.
 * type : "IN"(입고) 또는 "OUT"(출고)
 */
public class StockHistory {

    private Long id;
    private Long productId;          // 제품 id
    private String type;             // IN / OUT
    private int quantity;            // 수량
    private String remark;           // 비고(입출고 사유 메모)
    private String createdBy;        // 처리한 사람(아이디)
    private LocalDateTime createdAt; // 처리 일시

    // 화면 표시용(조인 결과). DB 컬럼은 아니지만 목록에서 함께 보여주기 위해 둔다.
    private String partNo;           // 부품번호
    private String productName;      // 제품명
    private String createdByName;    // 처리한 사람 이름(member.name, 없으면 아이디)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    /** 화면에 보여줄 한글 라벨 (입고/출고) */
    public String getTypeLabel() {
        return "IN".equals(type) ? "입고" : "출고";
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getPartNo() {
        return partNo;
    }

    public void setPartNo(String partNo) {
        this.partNo = partNo;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }
}
