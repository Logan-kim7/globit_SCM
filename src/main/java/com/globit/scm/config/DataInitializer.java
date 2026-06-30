package com.globit.scm.config;

import java.io.File;
import java.nio.file.Paths;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.globit.scm.domain.Member;
import com.globit.scm.service.MemberService;

// (참고) 기본 관리자 계정은 반드시 ADMIN 권한으로 만들어야 관리자 메뉴가 보입니다.

/**
 * 앱이 시작될 때 한 번 실행되는 초기화 코드.
 *
 *  1) 제품 사진 업로드 폴더가 없으면 만든다.
 *  2) 기본 관리자 계정(admin)이 없으면 만든다.
 *     -> 비밀번호 암호화 때문에 SQL이 아니라 여기(Java)에서 만든다.
 *        기본 아이디 : admin   /   기본 비번 : admin123
 *        (운영 시 로그인 후 비밀번호를 꼭 바꾸도록 안내하세요)
 */
@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {

    private final MemberService memberService;
    private final GlobitProperties globitProperties;

    public DataInitializer(MemberService memberService, GlobitProperties globitProperties) {
        this.memberService = memberService;
        this.globitProperties = globitProperties;
    }

    @Override
    public void run(String... args) {
        // 1) 업로드 폴더 준비
        File uploadFolder = Paths.get(globitProperties.getUploadDir()).toAbsolutePath().toFile();
        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
            System.out.println("[초기화] 업로드 폴더 생성: " + uploadFolder.getAbsolutePath());
        }

        // 2) 기본 관리자 계정 생성 (없을 때만)
        if (!memberService.isUsernameTaken("admin")) {
            Member admin = new Member();
            admin.setUsername("admin");
            admin.setPassword("admin123");   // join() 안에서 자동으로 암호화됨
            admin.setName("관리자");
            admin.setEmpNo("0001");
            admin.setPhone("000-0000-0000");
            admin.setAddress("전남사업실");
            admin.setPosition("관리자");
            admin.setDuty("시스템관리");
            admin.setDept("전남사업실");
            admin.setRole("ADMIN");          // ★ 관리자 권한으로 생성 (안 넣으면 USER 가 됨)
            memberService.join(admin);
            System.out.println("[초기화] 기본 관리자 계정 생성 완료 (아이디: admin / 비번: admin123 / 권한: ADMIN)");
        } else {
            // 이미 있는 admin 계정 보정 (예전 데이터): 권한/이름이 비어 있으면 채워준다
            Member admin = memberService.findByUsername("admin");
            if (admin != null) {
                if (!admin.isAdmin()) {
                    memberService.changeRole(admin.getId(), "ADMIN");
                    System.out.println("[초기화] 기존 admin 계정을 ADMIN 권한으로 승격했습니다.");
                }
                if (admin.getName() == null || admin.getName().isBlank()) {
                    memberService.changeName(admin.getId(), "관리자");
                    System.out.println("[초기화] 기존 admin 계정 이름을 '관리자' 로 설정했습니다.");
                }
            }
        }
    }
}
