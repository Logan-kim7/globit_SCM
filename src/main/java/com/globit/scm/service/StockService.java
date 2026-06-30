package com.globit.scm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.globit.scm.domain.StockHistory;
import com.globit.scm.domain.StockRow;
import com.globit.scm.mapper.StockMapper;

/**
 * 입출고 관련 업무 로직.
 *  - 입고/출고 처리
 *  - 입출고 목록(재고/최근이력) 조회
 *  - 특정 제품의 상세(재고 + 최근 이력) 조회 (아코디언에 사용)
 */
@Service
public class StockService {

    // 아코디언에 보여줄 최근 이력 개수
    private static final int RECENT_HISTORY_LIMIT = 10;

    private final StockMapper stockMapper;

    public StockService(StockMapper stockMapper) {
        this.stockMapper = stockMapper;
    }

    /**
     * 입고/출고 처리.
     * type 은 "IN"(입고) 또는 "OUT"(출고).
     */
    public void move(Long productId, String type, int quantity, String remark, String createdBy) {
        StockHistory history = new StockHistory();
        history.setProductId(productId);
        history.setType(type);
        history.setQuantity(quantity);
        history.setRemark(remark);
        history.setCreatedBy(createdBy);
        stockMapper.insertHistory(history);
    }

    /** 입출고 이력 1건 조회 */
    public StockHistory getHistory(Long id) {
        return stockMapper.findHistoryById(id);
    }

    /** 입출고 이력 1건 삭제 */
    public void deleteHistory(Long id) {
        stockMapper.deleteHistory(id);
    }

    /** 입출고 목록 행 조회 (검색어/카테고리 필터) */
    public List<StockRow> getStockRows(String keyword, String category) {
        return stockMapper.findStockRows(keyword, category);
    }

    /** 특정 제품의 현재 재고 */
    public int getStock(Long productId) {
        return stockMapper.getStock(productId);
    }

    /** 특정 제품의 최근 입출고 이력 */
    public List<StockHistory> getRecentHistory(Long productId) {
        return stockMapper.findRecentHistory(productId, RECENT_HISTORY_LIMIT);
    }
}
