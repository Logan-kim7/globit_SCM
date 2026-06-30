package com.globit.scm.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.globit.scm.config.GlobitProperties;
import com.globit.scm.domain.Member;
import com.globit.scm.domain.StockHistory;
import com.globit.scm.service.ActivityLogService;
import com.globit.scm.service.ProductService;
import com.globit.scm.service.StockService;

import jakarta.servlet.http.HttpSession;

/**
 * 입출고 컨트롤러.
 *  - 목록(검색/카테고리 필터)
 *  - 행 클릭 시 상세(재고 + 최근이력) : 아코디언용 JSON 응답
 *  - 입고/출고 등록
 */
@Controller
@RequestMapping("/stock")
public class StockController {

    private final StockService stockService;
    private final ProductService productService;
    private final GlobitProperties globitProperties;
    private final ActivityLogService activityLogService;

    public StockController(StockService stockService,
                           ProductService productService,
                           GlobitProperties globitProperties,
                           ActivityLogService activityLogService) {
        this.stockService = stockService;
        this.productService = productService;
        this.globitProperties = globitProperties;
        this.activityLogService = activityLogService;
    }

    /** 입출고 목록 화면 */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false, defaultValue = "전체") String category,
                       Model model) {

        model.addAttribute("rows", stockService.getStockRows(keyword, category));
        model.addAttribute("categories", productService.findCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        // 테이블에 한 번에 보일 행 수 (application.yml 의 globit.page-size)
        model.addAttribute("pageSize", globitProperties.getPageSize());
        return "stock/list";
    }

    /**
     * 특정 제품 상세 (아코디언에서 AJAX로 호출).
     * 현재 재고 + 최근 입출고 이력을 JSON 으로 돌려준다.
     */
    @GetMapping("/detail")
    @ResponseBody
    public Map<String, Object> detail(@RequestParam Long productId) {
        Map<String, Object> result = new HashMap<>();
        result.put("stock", stockService.getStock(productId));
        result.put("histories", stockService.getRecentHistory(productId));
        return result;
    }

    /** 입고/출고 등록 처리 */
    @PostMapping("/move")
    public String move(@RequestParam Long productId,
                       @RequestParam String type,       // IN 또는 OUT
                       @RequestParam int quantity,
                       @RequestParam(required = false) String remark,
                       HttpSession session) {

        Member loginMember = (Member) session.getAttribute("loginMember");
        String createdBy = (loginMember != null) ? loginMember.getUsername() : "unknown";

        stockService.move(productId, type, quantity, remark, createdBy);
        String actionLabel = "IN".equals(type) ? "입고" : "출고";
        String logDetail = "제품 id=" + productId + " / 수량 " + quantity;
        if (remark != null && !remark.isBlank()) {
            logDetail += " / 비고: " + remark;
        }
        activityLogService.record(createdBy, actionLabel, logDetail);

        // 처리 후 목록 화면으로 돌아간다.
        return "redirect:/stock/list";
    }

    /**
     * 입출고 이력 1건 삭제 (아코디언에서 AJAX로 호출).
     * 삭제 후 재고가 자동으로 다시 계산되므로 success 만 돌려준다.
     */
    @PostMapping("/history/delete")
    @ResponseBody
    public Map<String, Object> deleteHistory(@RequestParam Long id, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        StockHistory history = stockService.getHistory(id);
        stockService.deleteHistory(id);

        Member loginMember = (Member) session.getAttribute("loginMember");
        String actor = (loginMember != null) ? loginMember.getUsername() : "unknown";
        if (history != null) {
            String label = "IN".equals(history.getType()) ? "입고" : "출고";
            activityLogService.record(actor, "이력삭제",
                    label + " 이력 삭제 (제품 id=" + history.getProductId() + " / 수량 " + history.getQuantity() + ")");
        }

        result.put("success", true);
        return result;
    }
}
