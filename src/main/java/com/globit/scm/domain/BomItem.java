package com.globit.scm.domain;

/**
 * BOM 부품(라인) VO.
 * 단가/부가세는 추가 시점의 제품 값을 저장(스냅샷)하고, 배송비는 직접 입력한다.
 */
public class BomItem {

    private Long id;
    private Long bomId;
    private Long productId;
    private int quantity;            // 필요 수량
    private int unitPrice;           // 단가(스냅샷)
    private int vat;                 // 부가세(스냅샷)
    private int shippingFee;         // 배송비(직접 입력)
    private String remark;           // 비고(메모)

    // 화면 표시용(제품 조인 + 재고 집계). DB 컬럼 아님.
    private String partNo;           // 부품번호
    private String productName;      // 제품명
    private String category;         // 카테고리
    private String purchaseUrl;      // 구매 사이트
    private String photoPath;        // 사진
    private int stock;               // 현재 재고

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBomId() {
        return bomId;
    }

    public void setBomId(Long bomId) {
        this.bomId = bomId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPurchaseUrl() {
        return purchaseUrl;
    }

    public void setPurchaseUrl(String purchaseUrl) {
        this.purchaseUrl = purchaseUrl;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    /** 이 라인의 금액 = (단가 + 부가세) × 수량 + 배송비 */
    public long getLineAmount() {
        return (long) (unitPrice + vat) * quantity + shippingFee;
    }

    /** 재고 부족 여부 (필요 수량이 현재 재고보다 많으면 true) */
    public boolean isShortage() {
        return quantity > stock;
    }
}
