package com.globit.scm.domain;

/**
 * 소모량(출고) 통계 한 줄.
 *
 * - period : 기간 라벨 (일간="2026-06-02", 월간="2026-06", 년간="2026")
 * - partNo / productName : 부품별 통계일 때 채워짐 (전체 통계면 비어 있음)
 * - totalOut : 해당 기간/부품의 총 출고(소모) 수량
 */
public class ConsumptionRow {

    private String period;       // 기간 라벨
    private String partNo;       // 부품번호 (부품별 조회 시)
    private String productName;  // 제품명 (부품별 조회 시)
    private int totalOut;        // 소모량 합계

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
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

    public int getTotalOut() {
        return totalOut;
    }

    public void setTotalOut(int totalOut) {
        this.totalOut = totalOut;
    }
}
