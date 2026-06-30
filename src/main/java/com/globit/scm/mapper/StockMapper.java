package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.globit.scm.domain.StockHistory;
import com.globit.scm.domain.StockRow;

/**
 * 입출고 관련 DB 접근(Mapper) 인터페이스.
 * 실제 SQL 은 resources/mapper/stock-mapper.xml 에 있다.
 */
@Mapper
public interface StockMapper {

    /** 입고/출고 이력 1건 등록 */
    int insertHistory(StockHistory history);

    /** 입출고 이력 1건 조회 (삭제 전 확인/로그용) */
    StockHistory findHistoryById(Long id);

    /** 입출고 이력 1건 삭제 */
    int deleteHistory(Long id);

    /**
     * 입출고 목록 화면용 행 조회.
     * - keyword : 부품번호/제품명 검색어 (없으면 전체)
     * - category: 카테고리 (없거나 "전체"면 전체)
     */
    List<StockRow> findStockRows(@Param("keyword") String keyword,
                                 @Param("category") String category);

    /** 특정 제품의 현재 재고 (입고합 - 출고합) */
    int getStock(Long productId);

    /** 특정 제품의 최근 입출고 이력 목록 (최신순, limit 건) */
    List<StockHistory> findRecentHistory(@Param("productId") Long productId,
                                         @Param("limit") int limit);
}
