package com.globit.scm.domain;

import java.time.LocalDateTime;

/**
 * 제품 정보 VO.
 * DB의 product 테이블 한 행과 1:1로 대응된다.
 */
public class Product {

    private Long id;                 // 내부 식별자
    private String partNo;           // 부품번호
    private String name;             // 제품명
    private String photoPath;        // 사진 파일명(경로)
    private String purchaseUrl;      // 구매 사이트 주소
    private int unitPrice;           // 단가
    private int vat;                 // 부가세
    private int shippingFee;         // 배송비
    private int totalAmount;         // 금액(단가+부가세+배송비)
    private String category;         // 카테고리
    private String storageArea;      // 보관 구역
    private int minStock;            // 최저 유지량(이 수치 미만이면 구매요망)
    private String createdBy;        // 작성인(아이디)
    private LocalDateTime createdAt; // 작성일

    // 화면 표시용(조인/집계 결과). DB 컬럼 아님.
    private String createdByName;    // 작성인 이름(member.name, 없으면 아이디)
    private int stock;               // 현재 재고(입고합-출고합)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public String getPurchaseUrl() {
        return purchaseUrl;
    }

    public void setPurchaseUrl(String purchaseUrl) {
        this.purchaseUrl = purchaseUrl;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(int unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getVat() {
        return vat;
    }

    public void setVat(int vat) {
        this.vat = vat;
    }

    public int getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(int shippingFee) {
        this.shippingFee = shippingFee;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStorageArea() {
        return storageArea;
    }

    public void setStorageArea(String storageArea) {
        this.storageArea = storageArea;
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

    public int getMinStock() {
        return minStock;
    }

    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * 재고 부족 여부.
     * 최저 유지량(minStock)이 설정(1 이상)되어 있고, 현재 재고가 그보다 적으면 true.
     * (화면에서 빨간색 표시 + "구매요망" 메시지에 사용)
     */
    public boolean isLowStock() {
        return minStock > 0 && stock < minStock;
    }
}
