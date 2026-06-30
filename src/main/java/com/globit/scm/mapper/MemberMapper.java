package com.globit.scm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.globit.scm.domain.Member;

/**
 * 회원 관련 DB 접근(Mapper) 인터페이스.
 * 실제 SQL 은 resources/mapper/member-mapper.xml 에 있다.
 */
@Mapper
public interface MemberMapper {

    /** 회원 1명 등록 */
    int insertMember(Member member);

    /** 아이디로 회원 1명 조회 (없으면 null) */
    Member findByUsername(String username);

    /** 아이디 중복 개수 (0이면 사용 가능) */
    int countByUsername(String username);

    /** 전체 회원 목록 (관리자 페이지의 권한 관리용) */
    List<Member> findAllMembers();

    /** 특정 회원의 권한 변경 */
    int updateRole(@Param("id") Long id, @Param("role") String role);

    /** 특정 회원의 이름 변경 */
    int updateName(@Param("id") Long id, @Param("name") String name);

    /** 내 정보(프로필) 수정 */
    int updateProfile(Member member);

    /** 비밀번호 변경 */
    int updatePassword(@Param("id") Long id, @Param("password") String password);
}
