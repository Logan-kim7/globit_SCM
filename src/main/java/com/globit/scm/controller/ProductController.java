package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.globit.scm.domain.Member;
import com.globit.scm.domain.Product;
import com.globit.scm.service.ActivityLogService;
import com.globit.scm.service.ProductService;

import jakarta.servlet.http.HttpSession;

/**
 * 제품 등록 / 목록 컨트롤러.
 */
@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final ActivityLogService activityLogService;

    public ProductController(ProductService productService,
                           ActivityLogService activityLogService) {
        this.productService = productService;
        this.activityLogService = activityLogService;
    }

    /** 제품 등록 화면 */
    @GetMapping("/register")
    public String registerForm() {
        return "product/register";
    }

    /** 제품 등록 처리 (사진 파일 포함) */
    @PostMapping("/register")
    public String register(@RequestParam String partNo,
                           @RequestParam String name,
                           @RequestParam(required = false) String purchaseUrl,
                           @RequestParam(defaultValue = "0") int unitPrice,
                           @RequestParam(defaultValue = "0") int vat,
                           @RequestParam(defaultValue = "0") int shippingFee,
                           @RequestParam(required = false) String category,
                           @RequestParam(required = false) String storageArea,
                           @RequestParam(defaultValue = "0") int minStock,
                           @RequestParam(required = false) MultipartFile photo,
                           HttpSession session) {

        Product product = new Product();
        product.setPartNo(partNo);
        product.setName(name);
        product.setPurchaseUrl(purchaseUrl);
        product.setUnitPrice(unitPrice);
        product.setVat(vat);
        product.setShippingFee(shippingFee);
        product.setCategory(category);
        product.setStorageArea(storageArea);
        product.setMinStock(minStock);

        // 작성인 = 현재 로그인한 사람
        Member loginMember = (Member) session.getAttribute("loginMember");
        String createdBy = (loginMember != null) ? loginMember.getUsername() : "unknown";
        if (loginMember != null) {
            product.setCreatedBy(createdBy);
        }

        productService.register(product, photo);
        activityLogService.record(createdBy, "제품등록",
                "부품번호 " + partNo + " / 제품명 " + name);

        return "redirect:/product/list";
    }

    /** 제품 목록 화면 (검색어/카테고리 필터) */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false, defaultValue = "전체") String category,
                       Model model) {
        model.addAttribute("products", productService.findForList(keyword, category));
        model.addAttribute("categories", productService.findCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        return "product/list";
    }

    /** 제품 수정 화면 */
    @GetMapping("/edit")
    public String editForm(@RequestParam Long id, Model model) {
        Product product = productService.findById(id);
        if (product == null) {
            return "redirect:/product/list";
        }
        model.addAttribute("product", product);
        return "product/edit";
    }

    /** 제품 수정 처리 */
    @PostMapping("/edit")
    public String edit(@RequestParam Long id,
                       @RequestParam String partNo,
                       @RequestParam String name,
                       @RequestParam(required = false) String purchaseUrl,
                       @RequestParam(defaultValue = "0") int unitPrice,
                       @RequestParam(defaultValue = "0") int vat,
                       @RequestParam(defaultValue = "0") int shippingFee,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String storageArea,
                       @RequestParam(defaultValue = "0") int minStock,
                       @RequestParam(required = false) MultipartFile photo,
                       HttpSession session) {

        Product product = new Product();
        product.setId(id);
        product.setPartNo(partNo);
        product.setName(name);
        product.setPurchaseUrl(purchaseUrl);
        product.setUnitPrice(unitPrice);
        product.setVat(vat);
        product.setShippingFee(shippingFee);
        product.setCategory(category);
        product.setStorageArea(storageArea);
        product.setMinStock(minStock);

        productService.update(product, photo);

        Member loginMember = (Member) session.getAttribute("loginMember");
        String actor = (loginMember != null) ? loginMember.getUsername() : "unknown";
        activityLogService.record(actor, "제품수정", "부품번호 " + partNo + " / 제품명 " + name);

        return "redirect:/product/list";
    }

    /** 제품 삭제 처리 */
    @PostMapping("/delete")
    public String delete(@RequestParam Long id, HttpSession session) {
        Product product = productService.findById(id);
        productService.delete(id);

        Member loginMember = (Member) session.getAttribute("loginMember");
        String actor = (loginMember != null) ? loginMember.getUsername() : "unknown";
        String detail = (product != null) ? ("부품번호 " + product.getPartNo() + " / 제품명 " + product.getName())
                                          : ("id=" + id);
        activityLogService.record(actor, "제품삭제", detail);

        return "redirect:/product/list";
    }
}
