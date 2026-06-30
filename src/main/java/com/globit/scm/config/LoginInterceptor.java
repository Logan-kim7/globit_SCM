package com.globit.scm.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 로그인 체크 인터셉터.
 *
 * 세션에 "loginMember" 가 없으면 로그인 페이지로 보낸다.
 * (로그인/회원가입/정적자원 등은 WebConfig 에서 제외 처리한다)
 */
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession(false);

        // 로그인 정보가 있으면 통과
        if (session != null && session.getAttribute("loginMember") != null) {
            return true;
        }

        // 로그인 안 되어 있으면 로그인 페이지로 이동
        response.sendRedirect(request.getContextPath() + "/login");
        return false;
    }
}
