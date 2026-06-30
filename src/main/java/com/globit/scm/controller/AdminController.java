package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.globit.scm.domain.Member;
import com.globit.scm.service.ActivityLogService;
import com.globit.scm.service.MemberService;

import jakarta.servlet.http.HttpSession;

/**
 * 관리자 페이지 컨트롤러.
 *  - 회원 권한 관리 (/admin/members)
 *  - 활동 로그 조회 (/admin/logs)
 *
 * 모든 화면은 관리자(ADMIN)만 접근할 수 있다.
 * (LoginInterceptor 는 "로그인 여부"만 보므로, 여기서 별도로 관리자 여부를 확인한다)
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final MemberService memberService;
    private final ActivityLogService activityLogService;

    public AdminController(MemberService memberService,
                          ActivityLogService activityLogService) {
        this.memberService = memberService;
        this.activityLogService = activityLogService;
    }

    /** 세션에서 로그인한 회원을 꺼내, 관리자가 아니면 null 을 돌려준다. */
    private Member getAdminOrNull(HttpSession session) {
        Object obj = session.getAttribute("loginMember");
        if (obj instanceof Member member && member.isAdmin()) {
            return member;
        }
        return null;
    }

    // ====================== 회원 권한 관리 ======================

    /** 회원 목록(권한 관리) 화면 */
    @GetMapping("/members")
    public String members(HttpSession session, Model model) {
        if (getAdminOrNull(session) == null) {
            return "redirect:/";   // 관리자가 아니면 홈으로
        }
        model.addAttribute("members", memberService.findAllMembers());
        return "admin/members";
    }

    /** 권한 변경 처리 */
    @PostMapping("/members/role")
    public String changeRole(@RequestParam Long id,
                             @RequestParam String role,
                             @RequestParam(required = false) String username,
                             HttpSession session) {

        Member admin = getAdminOrNull(session);
        if (admin == null) {
            return "redirect:/";
        }

        memberService.changeRole(id, role);
        activityLogService.record(admin.getUsername(), "권한변경",
                (username != null ? username : ("id=" + id)) + " 권한을 " + role + " 로 변경");

        return "redirect:/admin/members";
    }

    /** 이름 변경 처리 */
    @PostMapping("/members/name")
    public String changeName(@RequestParam Long id,
                             @RequestParam(required = false) String name,
                             HttpSession session) {

        Member admin = getAdminOrNull(session);
        if (admin == null) {
            return "redirect:/";
        }

        memberService.changeName(id, name);
        activityLogService.record(admin.getUsername(), "이름변경",
                "회원 id=" + id + " 이름을 '" + (name == null ? "" : name) + "' 로 변경");

        return "redirect:/admin/members";
    }

    // ====================== 활동 로그 ======================

    /** 활동 로그 목록 화면 */
    @GetMapping("/logs")
    public String logs(HttpSession session, Model model) {
        if (getAdminOrNull(session) == null) {
            return "redirect:/";
        }
        model.addAttribute("logs", activityLogService.findAll());
        return "admin/logs";
    }
}
