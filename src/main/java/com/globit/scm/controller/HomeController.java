package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 메인(홈) 화면 컨트롤러.
 */
@Controller
public class HomeController {

    /** 첫 화면 */
    @GetMapping("/")
    public String home() {
        return "home/main";  //  /WEB-INF/views/home/main.jsp
    }
}
