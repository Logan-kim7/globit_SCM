package com.globit.scm.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.globit.scm.domain.Member;
import com.globit.scm.mapper.MemberMapper;

/**
 * 회원 관련 업무 로직.
 *  - 회원가입(비밀번호 암호화)
 *  - 로그인 검증
 *  - 아이디 중복 확인
 */
@Service
public class MemberService {

    private final MemberMapper memberMapper;

    // 비밀번호 암호화 도구(BCrypt). 같은 비번이라도 매번 다른 해시가 나오며 안전하다.
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public MemberService(MemberMapper memberMapper) {
        this.memberMapper = memberMapper;
    }

    /** 아이디가 이미 사용 중이면 true */
    public boolean isUsernameTaken(String username) {
        return memberMapper.countByUsername(username) > 0;
    }

    /**
     * 회원가입.
     * 비밀번호는 암호화해서 저장한다.
     */
    public void join(Member member) {
        String encoded = passwordEncoder.encode(member.getPassword());
        member.setPassword(encoded);
        memberMapper.insertMember(member);
    }

    /**
     * 로그인 검증.
     * 아이디로 회원을 찾고, 비밀번호가 맞으면 회원 정보를 돌려준다.
     * 실패하면 null 을 돌려준다.
     */
    public Member login(String username, String rawPassword) {
        Member member = memberMapper.findByUsername(username);
        if (member == null) {
            return null; // 아이디 없음
        }
        if (!passwordEncoder.matches(rawPassword, member.getPassword())) {
            return null; // 비밀번호 틀림
        }
        return member;
    }

    // ====================== 관리자 페이지용 ======================

    /** 아이디로 회원 1명 조회 (없으면 null) */
    public Member findByUsername(String username) {
        return memberMapper.findByUsername(username);
    }

    /** 전체 회원 목록 (관리자 권한 관리 화면용) */
    public List<Member> findAllMembers() {
        return memberMapper.findAllMembers();
    }

    /**
     * 회원 권한 변경.
     * role 은 "ADMIN" 또는 "USER" 만 허용한다.
     */
    public void changeRole(Long id, String role) {
        if (!"ADMIN".equals(role) && !"USER".equals(role)) {
            throw new IllegalArgumentException("허용되지 않은 권한 값: " + role);
        }
        memberMapper.updateRole(id, role);
    }

    /** 회원 이름 변경 */
    public void changeName(Long id, String name) {
        memberMapper.updateName(id, name);
    }

    /** 내 정보(프로필) 수정 */
    public void updateProfile(Member member) {
        memberMapper.updateProfile(member);
    }

    /**
     * 비밀번호 변경.
     * 현재 비밀번호가 맞아야만 새 비밀번호로 바꾼다. (성공 시 true)
     */
    public boolean changePassword(String username, String currentRaw, String newRaw) {
        Member member = memberMapper.findByUsername(username);
        if (member == null || !passwordEncoder.matches(currentRaw, member.getPassword())) {
            return false;
        }
        memberMapper.updatePassword(member.getId(), passwordEncoder.encode(newRaw));
        return true;
    }
}
