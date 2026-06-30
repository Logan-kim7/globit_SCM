package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.globit.scm.domain.Product;

/**
 * 제품 관련 DB 접근(Mapper) 인터페이스.
 * 실제 SQL 은 resources/mapper/product-mapper.xml 에 있다.
 */
@Mapper
public interface ProductMapper {

    /** 제품 1건 등록 */
    int insertProduct(Product product);

    /** 전체 제품 목록 (최신 등록순) - 부품 선택 박스 등에서 사용 */
    List<Product> findAll();

    /**
     * 제품 목록 화면용 조회 (현재 재고/최저유지량 포함, 검색·카테고리 필터).
     * - keyword : 부품번호/제품명 검색어 (없으면 전체)
     * - category: 카테고리 (없거나 "전체"면 전체)
     */
    List<Product> findForList(@Param("keyword") String keyword,
                              @Param("category") String category);

    /** 제품 1건 조회 (수정 화면용) */
    Product findById(Long id);

    /** 제품 수정 */
    int updateProduct(Product product);

    /** 제품 삭제 */
    int deleteProduct(Long id);

    /** 특정 제품의 입출고 이력 모두 삭제 (제품 삭제 시 함께 정리) */
    int deleteHistoryByProductId(Long productId);

    /** 카테고리 목록(중복 제거) - 검색 화면의 카테고리 선택용 */
    List<String> findCategories();
}
