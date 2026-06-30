package com.globit.scm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * GLOBIT SCM 시스템 시작 클래스.
 *
 * 실행 방법:
 *   1) 개발 실행 : 프로젝트 폴더에서  mvn spring-boot:run
 *   2) 빌드      : mvn package  ->  target/globit-scm.war 생성
 *
 * 접속 주소 : http://localhost:8080  (포트는 application.yml 에서 변경)
 */
@SpringBootApplication
@ConfigurationPropertiesScan  // GlobitProperties 같은 @ConfigurationProperties 클래스를 자동 등록
public class ScmApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScmApplication.class, args);
    }
}
