package com.globit.scm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.globit.scm.domain.Bom;
import com.globit.scm.domain.BomItem;
import com.globit.scm.domain.Product;
import com.globit.scm.mapper.BomMapper;

/**
 * BOM(자재명세서) 업무 로직.
 *  - BOM 생성/조회/수정/삭제/복사
 *  - 부품 추가/삭제 (추가 시 제품의 단가·부가세를 스냅샷으로 저장)
 */
@Service
public class BomService {

    private final BomMapper bomMapper;
    private final ProductService productService;

    public BomService(BomMapper bomMapper, ProductService productService) {
        this.bomMapper = bomMapper;
        this.productService = productService;
    }

    // ---------- BOM 헤더 ----------

    /** BOM 생성 후 새 id 를 돌려준다. */
    public Long create(String title, String description, String createdBy) {
        Bom bom = new Bom();
        bom.setTitle(title);
        bom.setDescription(description);
        bom.setCreatedBy(createdBy);
        bomMapper.insertBom(bom);
        return bom.getId();
    }

    /** BOM 목록 */
    public List<Bom> findAll() {
        return bomMapper.findAllBoms();
    }

    /** BOM 헤더 1건 */
    public Bom findById(Long id) {
        return bomMapper.findBomById(id);
    }

    /** 제목/개요 수정 */
    public void update(Long id, String title, String description) {
        bomMapper.updateBom(id, title, description);
    }

    /** BOM 삭제 (부품도 함께 삭제) */
    public void delete(Long id) {
        bomMapper.deleteItemsByBomId(id);
        bomMapper.deleteBom(id);
    }

    /**
     * BOM 복사.
     * 헤더(제목 뒤에 "(복사)")와 모든 부품을 그대로 새 BOM 으로 복제하고 새 id 를 돌려준다.
     */
    public Long copy(Long sourceId, String createdBy) {
        Bom source = bomMapper.findBomById(sourceId);
        if (source == null) {
            return null;
        }

        Long newId = create(source.getTitle() + " (복사)", source.getDescription(), createdBy);

        // 원본 부품을 그대로 복제 (단가/부가세/배송비 스냅샷 유지)
        List<BomItem> items = bomMapper.findItemsByBomId(sourceId);
        for (BomItem src : items) {
            BomItem copy = new BomItem();
            copy.setBomId(newId);
            copy.setProductId(src.getProductId());
            copy.setQuantity(src.getQuantity());
            copy.setUnitPrice(src.getUnitPrice());
            copy.setVat(src.getVat());
            copy.setShippingFee(src.getShippingFee());
            copy.setRemark(src.getRemark());
            bomMapper.insertItem(copy);
        }
        return newId;
    }

    // ---------- BOM 부품 ----------

    /** 특정 BOM 의 부품 목록 (제품정보 + 현재 재고 포함) */
    public List<BomItem> findItems(Long bomId) {
        return bomMapper.findItemsByBomId(bomId);
    }

    /**
     * 부품 추가.
     * 단가/부가세는 제품 마스터에서 현재 값을 가져와 스냅샷으로 저장하고,
     * 배송비는 입력값을 그대로 쓴다.
     */
    public void addItem(Long bomId, Long productId, int quantity, int shippingFee, String remark) {
        Product product = productService.findById(productId);
        if (product == null) {
            return; // 없는 제품이면 무시
        }
        BomItem item = new BomItem();
        item.setBomId(bomId);
        item.setProductId(productId);
        item.setQuantity(quantity > 0 ? quantity : 1);
        item.setUnitPrice(product.getUnitPrice());
        item.setVat(product.getVat());
        item.setShippingFee(Math.max(shippingFee, 0));
        item.setRemark(remark);
        bomMapper.insertItem(item);
    }

    /** 부품 1건 조회 */
    public BomItem getItem(Long itemId) {
        return bomMapper.findItemById(itemId);
    }

    /** 부품 수량/배송비 수정 */
    public void updateItem(Long itemId, int quantity, int shippingFee) {
        bomMapper.updateItem(itemId, quantity > 0 ? quantity : 1, Math.max(shippingFee, 0));
    }

    /** 부품 비고만 수정 (비고 팝업) */
    public void updateItemRemark(Long itemId, String remark) {
        bomMapper.updateItemRemark(itemId, remark);
    }

    /** 부품 1건 삭제 */
    public void deleteItem(Long itemId) {
        bomMapper.deleteItem(itemId);
    }
}
