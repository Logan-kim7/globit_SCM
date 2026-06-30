package com.globit.scm.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 웹 관련 공통 설정.
 *  1) 제품 사진(./upload 폴더)을 /upload/** 주소로 보여준다.
 *  2) 로그인 인터셉터를 등록한다. (로그인/회원가입/정적자원은 제외)
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final GlobitProperties globitProperties;

    public WebConfig(GlobitProperties globitProperties) {
        this.globitProperties = globitProperties;
    }

    /**
     * 업로드된 사진 파일을 웹에서 볼 수 있도록 매핑.
     * 예) ./upload/abc.jpg  ->  http://localhost:8080/upload/abc.jpg
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 설정의 upload-dir 을 실제 경로로 변환
        Path uploadPath = Paths.get(globitProperties.getUploadDir()).toAbsolutePath();
        String location = uploadPath.toUri().toString();   // file:/... 형태

        registry.addResourceHandler("/upload/**")
                .addResourceLocations(location);
    }

    /**
     * 로그인 인터셉터 등록.
     * - 모든 경로(/**)에 적용하되
     * - 로그인/회원가입/정적자원/H2콘솔 은 제외한다.
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",          // 로그인 화면/처리
                        "/logout",
                        "/join",           // 회원가입 화면/처리
                        "/join/**",        // 아이디 중복확인 등
                        "/css/**",         // 정적 자원
                        "/js/**",
                        "/lib/**",
                        "/upload/**",      // 제품 사진
                        "/h2-console/**",  // 개발용 DB 콘솔
                        "/favicon.ico"
                );
    }
}
