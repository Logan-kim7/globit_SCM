package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.globit.scm.domain.Bom;
import com.globit.scm.domain.BomItem;

/**
 * BOM(자재명세서) 관련 DB 접근(Mapper).
 * 실제 SQL 은 resources/mapper/bom-mapper.xml 에 있다.
 */
@Mapper
public interface BomMapper {

    // ---------- BOM 헤더 ----------

    /** BOM 1건 등록 (생성된 id 를 객체에 채워준다) */
    int insertBom(Bom bom);

    /** BOM 목록 (부품수/총액/작성자이름 포함, 최신순) */
    List<Bom> findAllBoms();

    /** BOM 1건 조회 (헤더) */
    Bom findBomById(Long id);

    /** BOM 제목/개요 수정 */
    int updateBom(@Param("id") Long id,
                  @Param("title") String title,
                  @Param("description") String description);

    /** BOM 삭제 */
    int deleteBom(Long id);

    // ---------- BOM 부품(라인) ----------

    /** 부품 1건 추가 */
    int insertItem(BomItem item);

    /** 특정 BOM 의 부품 목록 (제품 조인 + 현재 재고 포함) */
    List<BomItem> findItemsByBomId(Long bomId);

    /** 부품 1건 조회 (수정/삭제 시 BOM id 확인용) */
    BomItem findItemById(Long id);

    /** 부품 수량/배송비 수정 */
    int updateItem(@Param("id") Long id,
                   @Param("quantity") int quantity,
                   @Param("shippingFee") int shippingFee);

    /** 부품 비고만 수정 (비고 팝업에서 사용) */
    int updateItemRemark(@Param("id") Long id, @Param("remark") String remark);

    /** 부품 1건 삭제 */
    int deleteItem(Long id);

    /** 특정 BOM 의 부품 전부 삭제 (BOM 삭제 시 함께 정리) */
    int deleteItemsByBomId(Long bomId);
}
