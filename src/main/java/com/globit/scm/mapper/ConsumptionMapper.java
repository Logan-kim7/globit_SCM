package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.globit.scm.domain.ConsumptionRow;

/**
 * 소모량(출고) 통계 DB 접근(Mapper) 인터페이스.
 * 실제 SQL 은 resources/mapper/consumption-mapper.xml 에 있다.
 *
 * unit : "DAY"(일간) / "MONTH"(월간) / "YEAR"(년간)
 * productId : 특정 부품만 볼 때 그 제품 id (null 이면 전체 합계)
 */
@Mapper
public interface ConsumptionMapper {

    /** 전체 합계 소모량 통계 (기간별로 합쳐서) */
    List<ConsumptionRow> findTotalConsumption(@Param("unit") String unit);

    /** 부품별 소모량 통계 (기간 + 부품별로) */
    List<ConsumptionRow> findConsumptionByProduct(@Param("unit") String unit,
                                                  @Param("productId") Long productId);
}
