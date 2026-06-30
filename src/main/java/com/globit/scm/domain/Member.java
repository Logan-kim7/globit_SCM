package com.globit.scm.domain;

import java.time.LocalDateTime;

/**
 * 회원(사원) 정보 VO.
 * DB의 member 테이블 한 행과 1:1로 대응된다.
 */
public class Member {

    private Long id;                 // 내부 식별자
    private String username;         // 로그인 아이디
    private String password;         // 비밀번호(BCrypt 암호화)
    private String name;             // 사원 이름(실명)
    private String empNo;            // 사원번호
    private String phone;            // 전화번호
    private String address;          // 주소
    private String position;         // 직위
    private String duty;             // 직책
    private String dept;             // 소속
    private String role;             // 권한 : "ADMIN"(관리자) / "USER"(일반사용자)
    private LocalDateTime createdAt; // 가입일시

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDuty() {
        return duty;
    }

    public void setDuty(String duty) {
        this.duty = duty;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    /** 관리자인지 여부 (화면/권한 체크에 사용) */
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }

    /** 화면 표시용 권한 라벨 */
    public String getRoleLabel() {
        return "ADMIN".equals(role) ? "관리자" : "일반사용자";
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
