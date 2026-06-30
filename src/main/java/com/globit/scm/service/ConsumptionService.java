package com.globit.scm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.globit.scm.domain.ConsumptionRow;
import com.globit.scm.mapper.ConsumptionMapper;

/**
 * 소모량(출고) 통계 업무 로직.
 *  - 전체 소모량 / 부품별 소모량
 *  - 일간(DAY) / 월간(MONTH) / 년간(YEAR)
 */
@Service
public class ConsumptionService {

    private final ConsumptionMapper consumptionMapper;

    public ConsumptionService(ConsumptionMapper consumptionMapper) {
        this.consumptionMapper = consumptionMapper;
    }

    /** 전체 합계 소모량 통계 */
    public List<ConsumptionRow> getTotalConsumption(String unit) {
        return consumptionMapper.findTotalConsumption(unit);
    }

    /**
     * 부품별 소모량 통계.
     * productId 가 null 이면 모든 부품을 부품별로 묶어서 보여준다.
     */
    public List<ConsumptionRow> getConsumptionByProduct(String unit, Long productId) {
        return consumptionMapper.findConsumptionByProduct(unit, productId);
    }
}
