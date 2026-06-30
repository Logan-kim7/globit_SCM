package com.globit.scm.domain;

import java.time.LocalDateTime;

/**
 * 활동 로그 VO.
 * 누가(username) 무엇을(action) 어떻게(detail) 언제(createdAt) 했는지 기록한다.
 * 관리자 페이지에서 목록으로 보여준다.
 */
public class ActivityLog {

    private Long id;
    private String username;         // 행동한 사람(아이디)
    private String action;           // 행동 종류 (로그인, 제품등록, 입고, 출고, 권한변경 등)
    private String detail;           // 상세 설명
    private LocalDateTime createdAt; // 발생 일시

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

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
