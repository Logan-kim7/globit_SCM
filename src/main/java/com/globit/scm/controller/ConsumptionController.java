package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.globit.scm.service.ConsumptionService;
import com.globit.scm.service.ProductService;

/**
 * 소모량(출고) 통계 컨트롤러.
 *  - unit : DAY(일간) / MONTH(월간) / YEAR(년간)
 *  - mode : total(전체) / product(부품별)
 *  - productId : 부품별에서 특정 제품만 볼 때 (없으면 모든 부품)
 */
@Controller
@RequestMapping("/consumption")
public class ConsumptionController {

    private final ConsumptionService consumptionService;
    private final ProductService productService;

    public ConsumptionController(ConsumptionService consumptionService,
                                 ProductService productService) {
        this.consumptionService = consumptionService;
        this.productService = productService;
    }

    /** 소모량 통계 화면 */
    @GetMapping("/stats")
    public String stats(@RequestParam(defaultValue = "MONTH") String unit,
                        @RequestParam(defaultValue = "total") String mode,
                        @RequestParam(required = false) Long productId,
                        Model model) {

        if ("product".equals(mode)) {
            // 부품별 소모량 (productId 가 없으면 전체 부품을 부품별로)
            model.addAttribute("rows", consumptionService.getConsumptionByProduct(unit, productId));
        } else {
            // 전체 합계 소모량
            model.addAttribute("rows", consumptionService.getTotalConsumption(unit));
        }

        // 화면 상태 유지 + 부품 선택 박스용 제품 목록
        model.addAttribute("unit", unit);
        model.addAttribute("mode", mode);
        model.addAttribute("productId", productId);
        model.addAttribute("products", productService.findAll());

        return "consumption/stats";
    }
}
