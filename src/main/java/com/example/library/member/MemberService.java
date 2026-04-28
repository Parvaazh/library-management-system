package com.example.library.member;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> findMembers(String query) {
        return StringUtils.hasText(query)
                ? memberRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(query, query)
                : memberRepository.findAll();
    }

    public Member save(Member member) {
        member.setName(member.getName().trim());
        member.setEmail(member.getEmail().trim());
        member.setPhone(member.getPhone().trim());
        return memberRepository.save(member);
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Member findById(long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
    }

    public long countAll() {
        return memberRepository.count();
    }
}
