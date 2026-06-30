package com.globit.scm.domain;

import java.time.LocalDateTime;

/**
 * BOM(자재명세서) 헤더 VO.
 * 하나의 BOM 은 제목/개요 + 여러 부품(BomItem) 으로 구성된다.
 */
public class Bom {

    private Long id;
    private String title;            // 제목
    private String description;      // 개요(설명)
    private String createdBy;        // 작성자(아이디)
    private LocalDateTime createdAt; // 작성일

    // 화면 표시용(조인/집계 결과). DB 컬럼 아님.
    private String createdByName;    // 작성자 이름(member.name, 없으면 아이디)
    private int itemCount;           // 부품 개수
    private long totalAmount;        // 총 금액 합계

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }
}
