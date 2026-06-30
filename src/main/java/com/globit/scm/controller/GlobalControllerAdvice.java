package com.globit.scm.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.globit.scm.config.GlobitProperties;

/**
 * 모든 화면(JSP)에서 공통으로 쓰는 값을 자동으로 넣어준다.
 * 덕분에 각 Controller 마다 회사명/사업소명을 따로 넣지 않아도 된다.
 *
 *  - companyName : 회사명 (GLOBIT)
 *  - officeName  : 소속 사업소 (전남사업실)
 */
@ControllerAdvice
public class GlobalControllerAdvice {

    private final GlobitProperties globitProperties;

    public GlobalControllerAdvice(GlobitProperties globitProperties) {
        this.globitProperties = globitProperties;
    }

    @ModelAttribute("companyName")
    public String companyName() {
        return globitProperties.getCompanyName();
    }

    @ModelAttribute("officeName")
    public String officeName() {
        return globitProperties.getOfficeName();
    }
}
