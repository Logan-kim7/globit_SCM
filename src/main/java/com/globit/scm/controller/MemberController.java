package com.globit.scm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.globit.scm.domain.Member;
import com.globit.scm.service.ActivityLogService;
import com.globit.scm.service.MemberService;

import jakarta.servlet.http.HttpSession;

/**
 * 회원가입 / 로그인 / 로그아웃 컨트롤러.
 */
@Controller
public class MemberController {

    private final MemberService memberService;
    private final ActivityLogService activityLogService;

    public MemberController(MemberService memberService,
                           ActivityLogService activityLogService) {
        this.memberService = memberService;
        this.activityLogService = activityLogService;
    }

    // ====================== 로그인 ======================

    /** 로그인 화면 */
    @GetMapping("/login")
    public String loginForm(HttpSession session) {
        // 이미 로그인 되어 있으면 홈으로
        if (session.getAttribute("loginMember") != null) {
            return "redirect:/";
        }
        return "login";
    }

    /** 로그인 처리 */
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        Member member = memberService.login(username, password);
        if (member == null) {
            // 실패 시 에러 메시지와 함께 다시 로그인 화면
            model.addAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
            return "login";
        }

        // 성공: 세션에 로그인 정보 저장
        session.setAttribute("loginMember", member);
        activityLogService.record(member.getUsername(), "로그인", "로그인 성공");
        return "redirect:/";
    }

    /** 로그아웃 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();   // 세션 전체 삭제
        return "redirect:/login";
    }

    // ====================== 회원가입 ======================

    /** 회원가입 화면 */
    @GetMapping("/join")
    public String joinForm() {
        return "join";
    }

    /** 회원가입 처리 */
    @PostMapping("/join")
    public String join(@RequestParam String username,
                       @RequestParam String password,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) String empNo,
                       @RequestParam(required = false) String phone,
                       @RequestParam(required = false) String address,
                       @RequestParam(required = false) String position,
                       @RequestParam(required = false) String duty,
                       @RequestParam(required = false) String dept,
                       Model model) {

        // 아이디 중복 확인
        if (memberService.isUsernameTaken(username)) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "join";
        }

        Member member = new Member();
        member.setUsername(username);
        member.setPassword(password);
        member.setName(name);
        member.setEmpNo(empNo);
        member.setPhone(phone);
        member.setAddress(address);
        member.setPosition(position);
        member.setDuty(duty);
        member.setDept(dept);

        memberService.join(member);
        activityLogService.record(username, "회원가입", "신규 회원 가입");

        // 가입 완료 후 로그인 화면으로
        model.addAttribute("joined", true);
        return "login";
    }

    /**
     * 아이디 중복 확인 (회원가입 화면의 [중복확인] 버튼에서 AJAX 호출).
     * 사용 가능하면 true, 이미 있으면 false 를 돌려준다.
     */
    @GetMapping("/join/check")
    @ResponseBody
    public boolean checkUsername(@RequestParam String username) {
        return !memberService.isUsernameTaken(username);
    }

    // ====================== 내 정보 ======================

    /** 내 정보 수정 화면 */
    @GetMapping("/my")
    public String myInfo(HttpSession session, Model model) {
        Member login = (Member) session.getAttribute("loginMember");
        if (login == null) {
            return "redirect:/login";
        }
        model.addAttribute("member", memberService.findByUsername(login.getUsername()));
        return "my/edit";
    }

    /** 내 정보(프로필) 수정 처리 */
    @PostMapping("/my/update")
    public String updateMyInfo(@RequestParam(required = false) String name,
                               @RequestParam(required = false) String phone,
                               @RequestParam(required = false) String address,
                               @RequestParam(required = false) String position,
                               @RequestParam(required = false) String duty,
                               @RequestParam(required = false) String dept,
                               HttpSession session) {

        Member login = (Member) session.getAttribute("loginMember");
        if (login == null) {
            return "redirect:/login";
        }

        Member member = memberService.findByUsername(login.getUsername());
        member.setName(name);
        member.setPhone(phone);
        member.setAddress(address);
        member.setPosition(position);
        member.setDuty(duty);
        member.setDept(dept);
        memberService.updateProfile(member);

        // 화면(상단바 등)에 바로 반영되도록 세션의 로그인 정보를 새로고침
        session.setAttribute("loginMember", memberService.findByUsername(login.getUsername()));
        activityLogService.record(login.getUsername(), "내정보수정", "프로필 정보 수정");

        return "redirect:/my?updated=1";
    }

    /** 비밀번호 변경 처리 */
    @PostMapping("/my/password")
    public String changeMyPassword(@RequestParam String currentPassword,
                                   @RequestParam String newPassword,
                                   HttpSession session) {

        Member login = (Member) session.getAttribute("loginMember");
        if (login == null) {
            return "redirect:/login";
        }

        boolean ok = memberService.changePassword(login.getUsername(), currentPassword, newPassword);
        if (ok) {
            activityLogService.record(login.getUsername(), "비밀번호변경", "비밀번호 변경");
            return "redirect:/my?pwok=1";
        }
        return "redirect:/my?pwerr=1";
    }
}
