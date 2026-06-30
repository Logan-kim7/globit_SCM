package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 도움말(사용 설명) 화면 컨트롤러.
 */
@Controller
public class HelpController {

    /** 도움말 화면 */
    @GetMapping("/help")
    public String help() {
        return "help";
    }
}
