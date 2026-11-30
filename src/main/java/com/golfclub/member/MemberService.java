package com.golfclub.member;

import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Iterable<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> searchByName(String name) {
        return memberRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Member> searchByMembershipType(String membershipType) {
        return memberRepository.findByMembershipTypeIgnoreCase(membershipType);
    }

    public List<Member> searchByPhoneNumber(String phoneNumber) {
        return memberRepository.findByPhoneNumber(phoneNumber);
    }

    public List<Member> searchByTournamentStartDate(LocalDate startDate) {
        return memberRepository.findByTournamentStartDate(startDate);
    }
}