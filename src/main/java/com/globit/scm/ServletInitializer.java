package com.globit.scm;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * 외부 톰캣(WAS)에 war 파일로 배포할 때 사용되는 진입점.
 *
 * 내장 톰캣(mvn spring-boot:run)으로 실행할 때는 사용되지 않으며,
 * 나중에 GLOBIT 측에서 별도 톰캣 서버에 배포할 경우를 대비해 둔 것이다.
 */
public class ServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(ScmApplication.class);
    }
}
