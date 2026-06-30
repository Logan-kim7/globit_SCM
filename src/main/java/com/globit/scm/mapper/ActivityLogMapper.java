package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.globit.scm.domain.ActivityLog;

/**
 * 활동 로그 DB 접근(Mapper) 인터페이스.
 * 실제 SQL 은 resources/mapper/activity-log-mapper.xml 에 있다.
 */
@Mapper
public interface ActivityLogMapper {

    /** 로그 1건 기록 */
    int insertLog(ActivityLog log);

    /** 전체 로그 목록 (관리자 페이지용, 최신순) */
    List<ActivityLog> findAllLogs();
}
