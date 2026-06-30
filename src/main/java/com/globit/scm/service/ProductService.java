package com.globit.scm.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.globit.scm.config.GlobitProperties;
import com.globit.scm.domain.Product;
import com.globit.scm.mapper.ProductMapper;

/**
 * 제품 관련 업무 로직.
 *  - 제품 등록(사진 파일 저장 포함)
 *  - 제품 목록/상세 조회
 *  - 카테고리 목록 조회
 */
@Service
public class ProductService {

    private final ProductMapper productMapper;
    private final GlobitProperties globitProperties;

    public ProductService(ProductMapper productMapper, GlobitProperties globitProperties) {
        this.productMapper = productMapper;
        this.globitProperties = globitProperties;
    }

    /**
     * 제품 등록.
     *  1) 사진 파일이 있으면 업로드 폴더에 저장하고 파일명을 product 에 기록
     *  2) 금액(단가+부가세+배송비) 자동 계산
     *  3) DB 저장
     */
    public void register(Product product, MultipartFile photo) {
        // 1) 사진 저장
        if (photo != null && !photo.isEmpty()) {
            String savedName = savePhoto(photo);
            product.setPhotoPath(savedName);
        }

        // 2) 금액 계산 (혹시 화면에서 안 넘어와도 서버에서 다시 계산)
        product.setTotalAmount(product.getUnitPrice() + product.getVat() + product.getShippingFee());

        // 3) 저장
        productMapper.insertProduct(product);
    }

    /**
     * 사진 파일을 업로드 폴더에 저장하고, 저장된 파일명을 돌려준다.
     * 파일명이 겹치지 않도록 UUID 를 붙인다.
     */
    private String savePhoto(MultipartFile photo) {
        try {
            // 업로드 폴더 준비 (없으면 생성)
            File uploadFolder = Paths.get(globitProperties.getUploadDir()).toAbsolutePath().toFile();
            if (!uploadFolder.exists()) {
                uploadFolder.mkdirs();
            }

            // 원본 확장자 유지
            String originalName = photo.getOriginalFilename();
            String ext = "";
            if (originalName != null && originalName.contains(".")) {
                ext = originalName.substring(originalName.lastIndexOf("."));
            }

            // 겹치지 않는 새 파일명
            String savedName = UUID.randomUUID().toString().replace("-", "") + ext;

            // 실제 저장
            File target = new File(uploadFolder, savedName);
            photo.transferTo(target);

            return savedName;
        } catch (IOException e) {
            // 초급자도 알아볼 수 있게 런타임 예외로 감싸 던진다.
            throw new RuntimeException("사진 저장 중 오류가 발생했습니다.", e);
        }
    }

    /** 전체 제품 목록 (부품 선택 박스 등) */
    public List<Product> findAll() {
        return productMapper.findAll();
    }

    /** 제품 목록 화면용 조회 (재고/최저유지량 + 검색·카테고리 필터) */
    public List<Product> findForList(String keyword, String category) {
        return productMapper.findForList(keyword, category);
    }

    /** 제품 1건 조회 */
    public Product findById(Long id) {
        return productMapper.findById(id);
    }

    /**
     * 제품 수정.
     *  - 사진을 새로 올렸으면 저장하고 photoPath 를 채운다(없으면 기존 사진 유지).
     *  - 금액(단가+부가세+배송비) 재계산 후 DB 갱신.
     */
    public void update(Product product, MultipartFile photo) {
        if (photo != null && !photo.isEmpty()) {
            String savedName = savePhoto(photo);
            product.setPhotoPath(savedName);
        }
        product.setTotalAmount(product.getUnitPrice() + product.getVat() + product.getShippingFee());
        productMapper.updateProduct(product);
    }

    /**
     * 제품 삭제.
     * 관련 입출고 이력을 먼저 지우고 제품을 삭제한다.
     */
    public void delete(Long id) {
        productMapper.deleteHistoryByProductId(id);
        productMapper.deleteProduct(id);
    }

    /** 카테고리 목록 */
    public List<String> findCategories() {
        return productMapper.findCategories();
    }
}
