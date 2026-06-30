package com.globit.scm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.globit.scm.domain.ActivityLog;
import com.globit.scm.mapper.ActivityLogMapper;

/**
 * 활동 로그 업무 로직.
 *  - 주요 행동(로그인, 제품등록, 입출고, 권한변경 등)을 기록한다.
 *  - 관리자 페이지에서 전체 로그를 조회한다.
 *
 * 로그 기록이 실패해도 본래 업무(로그인/등록 등)는 막히면 안 되므로,
 * record() 안에서 예외를 잡아 무시한다.
 */
@Service
public class ActivityLogService {

    private final ActivityLogMapper activityLogMapper;

    public ActivityLogService(ActivityLogMapper activityLogMapper) {
        this.activityLogMapper = activityLogMapper;
    }

    /**
     * 로그 1건 기록.
     * @param username 행동한 사람(아이디)
     * @param action   행동 종류 (예: "로그인", "제품등록", "입고", "출고", "권한변경")
     * @param detail   상세 설명
     */
    public void record(String username, String action, String detail) {
        try {
            ActivityLog log = new ActivityLog();
            log.setUsername(username);
            log.setAction(action);
            log.setDetail(detail);
            activityLogMapper.insertLog(log);
        } catch (Exception e) {
            // 로그 기록 실패가 실제 업무를 막지 않도록 조용히 넘어간다.
            System.err.println("[활동로그] 기록 실패: " + e.getMessage());
        }
    }

    /** 전체 로그 목록 (관리자 페이지용, 최신순) */
    public List<ActivityLog> findAll() {
        return activityLogMapper.findAllLogs();
    }
}
