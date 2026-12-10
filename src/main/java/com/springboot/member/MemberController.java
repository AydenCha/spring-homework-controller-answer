package com.springboot.member;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@ResponseBody
@RequestMapping("/v1/members")
public class MemberController {
    private final Map<Long, Map<String, Object>> members = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> member1 = new HashMap<>();
        long memberId = 1L;
        member1.put("memberId", memberId);
        member1.put("email", "hgd@gmail.com");
        member1.put("name", "홍길동");
        member1.put("phone", "010-1234-5678");

        members.put(memberId, member1);
    }

    // 1. 회원 정보 수정: PATCH /v1/members/1 (Body: x-www-form-urlencoded, phone=010-1111-2222)
    @PatchMapping("/{member-id}")
    public ResponseEntity<Map<String, Object>> patchMember(@PathVariable("member-id") long memberId,
                                                           @RequestParam("phone") String phone) {
        Map<String, Object> member = members.get(memberId); // 회원 정보 Map을 꺼내
        member.put("phone", phone);                           // phone 값만 바꾼다
        return ResponseEntity.ok(member);                     // 200 OK + 회원 정보(JSON)
    }

    // 2. 회원 정보 삭제: DELETE /v1/members/1
    @DeleteMapping("/{member-id}")
    public ResponseEntity<Void> deleteMember(@PathVariable("member-id") long memberId) {
        members.remove(memberId);                    // Map에서 회원 정보를 지운다
        return ResponseEntity.noContent().build();   // 204 No Content, 본문 없음
    }
}
