package com.globit.scm.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.yml 의 "globit.*" 설정값을 담는 클래스.
 *
 * 예) application.yml
 *   globit:
 *     company-name: GLOBIT
 *     office-name: 전남사업실
 *     upload-dir: ./upload
 *     page-size: 15
 *
 * 코드 곳곳에서 회사명/사업소명 등을 하드코딩하지 않고 이 값을 가져다 쓴다.
 * 값을 바꾸고 싶으면 application.yml 만 수정하면 된다.
 */
@ConfigurationProperties(prefix = "globit")
public class GlobitProperties {

    private String companyName = "GLOBIT";   // 회사명
    private String officeName = "전남사업실";  // 소속 사업소
    private String uploadDir = "./upload";    // 제품 사진 저장 폴더
    private int pageSize = 15;                 // 입출고 테이블 표시 행 수

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public String getUploadDir() {
        return uploadDir;
    }

    public void setUploadDir(String uploadDir) {
        this.uploadDir = uploadDir;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }
}
