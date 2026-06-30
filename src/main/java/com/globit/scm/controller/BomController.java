package com.globit.scm.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.globit.scm.domain.Bom;
import com.globit.scm.domain.BomItem;
import com.globit.scm.domain.Member;
import com.globit.scm.service.ActivityLogService;
import com.globit.scm.service.BomService;
import com.globit.scm.service.ProductService;

import jakarta.servlet.http.HttpSession;

/**
 * BOM(자재명세서) 컨트롤러.
 *  - 목록 / 생성 / 상세(부품 관리) / 복사 / 삭제
 */
@Controller
@RequestMapping("/bom")
public class BomController {

    private final BomService bomService;
    private final ProductService productService;
    private final ActivityLogService activityLogService;

    public BomController(BomService bomService,
                         ProductService productService,
                         ActivityLogService activityLogService) {
        this.bomService = bomService;
        this.productService = productService;
        this.activityLogService = activityLogService;
    }

    private String currentUser(HttpSession session) {
        Member m = (Member) session.getAttribute("loginMember");
        return (m != null) ? m.getUsername() : "unknown";
    }

    /** BOM 목록 */
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("boms", bomService.findAll());
        return "bom/list";
    }

    /** BOM 생성 화면 (제목 + 개요) */
    @GetMapping("/new")
    public String newForm() {
        return "bom/form";
    }

    /** BOM 생성 처리 → 상세(부품 추가) 화면으로 이동 */
    @PostMapping("/create")
    public String create(@RequestParam String title,
                         @RequestParam(required = false) String description,
                         HttpSession session) {
        String actor = currentUser(session);
        Long id = bomService.create(title, description, actor);
        activityLogService.record(actor, "BOM등록", "BOM 생성: " + title);
        return "redirect:/bom/view?id=" + id;
    }

    /** BOM 상세 (개요 + 부품 목록 + 부품추가 폼) */
    @GetMapping("/view")
    public String view(@RequestParam Long id, Model model) {
        Bom bom = bomService.findById(id);
        if (bom == null) {
            return "redirect:/bom/list";
        }
        List<BomItem> items = bomService.findItems(id);

        // 합계와 재고부족 여부 계산
        long total = 0;
        boolean anyShortage = false;
        for (BomItem it : items) {
            total += it.getLineAmount();
            if (it.isShortage()) {
                anyShortage = true;
            }
        }

        model.addAttribute("bom", bom);
        model.addAttribute("items", items);
        model.addAttribute("totalAmount", total);
        model.addAttribute("anyShortage", anyShortage);
        model.addAttribute("products", productService.findAll()); // 부품 추가용 선택 목록
        return "bom/view";
    }

    /** 개요/제목 수정 */
    @PostMapping("/update")
    public String update(@RequestParam Long id,
                         @RequestParam String title,
                         @RequestParam(required = false) String description,
                         HttpSession session) {
        bomService.update(id, title, description);
        activityLogService.record(currentUser(session), "BOM수정", "BOM 개요 수정: " + title);
        return "redirect:/bom/view?id=" + id;
    }

    /** 부품 추가 */
    @PostMapping("/item/add")
    public String addItem(@RequestParam Long bomId,
                          @RequestParam Long productId,
                          @RequestParam(defaultValue = "1") int quantity,
                          @RequestParam(defaultValue = "0") int shippingFee,
                          @RequestParam(required = false) String remark,
                          HttpSession session) {
        bomService.addItem(bomId, productId, quantity, shippingFee, remark);
        activityLogService.record(currentUser(session), "BOM부품추가", "BOM id=" + bomId + " 부품 추가");
        return "redirect:/bom/view?id=" + bomId;
    }

    /** 부품 수정 (수량/배송비) */
    @PostMapping("/item/update")
    public String updateItem(@RequestParam Long id,
                             @RequestParam(defaultValue = "1") int quantity,
                             @RequestParam(defaultValue = "0") int shippingFee,
                             HttpSession session) {
        BomItem item = bomService.getItem(id);
        Long bomId = (item != null) ? item.getBomId() : null;
        bomService.updateItem(id, quantity, shippingFee);
        activityLogService.record(currentUser(session), "BOM부품수정", "BOM 부품 수정 (id=" + id + ")");
        if (bomId == null) {
            return "redirect:/bom/list";
        }
        return "redirect:/bom/view?id=" + bomId;
    }

    /** 부품 비고 수정 (비고 팝업에서 저장) */
    @PostMapping("/item/remark")
    public String updateItemRemark(@RequestParam Long id,
                                   @RequestParam(required = false) String remark,
                                   HttpSession session) {
        BomItem item = bomService.getItem(id);
        Long bomId = (item != null) ? item.getBomId() : null;
        bomService.updateItemRemark(id, remark);
        activityLogService.record(currentUser(session), "BOM부품비고수정", "BOM 부품 비고 수정 (id=" + id + ")");
        if (bomId == null) {
            return "redirect:/bom/list";
        }
        return "redirect:/bom/view?id=" + bomId;
    }

    /** 부품 삭제 */
    @PostMapping("/item/delete")
    public String deleteItem(@RequestParam Long id, HttpSession session) {
        BomItem item = bomService.getItem(id);
        Long bomId = (item != null) ? item.getBomId() : null;
        bomService.deleteItem(id);
        activityLogService.record(currentUser(session), "BOM부품삭제", "BOM 부품 삭제 (id=" + id + ")");
        if (bomId == null) {
            return "redirect:/bom/list";
        }
        return "redirect:/bom/view?id=" + bomId;
    }

    /** BOM 복사 → 새 BOM 상세로 이동 */
    @PostMapping("/copy")
    public String copy(@RequestParam Long id, HttpSession session) {
        String actor = currentUser(session);
        Long newId = bomService.copy(id, actor);
        if (newId == null) {
            return "redirect:/bom/list";
        }
        activityLogService.record(actor, "BOM복사", "BOM id=" + id + " 복사 -> id=" + newId);
        return "redirect:/bom/view?id=" + newId;
    }

    /** BOM 삭제 */
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, HttpSession session) {
        Bom bom = bomService.findById(id);
        bomService.delete(id);
        String title = (bom != null) ? bom.getTitle() : ("id=" + id);
        activityLogService.record(currentUser(session), "BOM삭제", "BOM 삭제: " + title);
        return "redirect:/bom/list";
    }
}
