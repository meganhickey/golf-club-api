package com.golfclub.member;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public Iterable<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberService.saveMember(member);
    }

    @GetMapping("/search/name")
    public List<Member> searchByName(@RequestParam String name) {
        return memberService.searchByName(name);
    }

    @GetMapping("/search/type")
    public List<Member> searchByMembershipType(@RequestParam String type) {
        return memberService.searchByMembershipType(type);
    }

    @GetMapping("/search/phone")
    public List<Member> searchByPhoneNumber(@RequestParam String phoneNumber) {
        return memberService.searchByPhoneNumber(phoneNumber);
    }

    @GetMapping("/search/tournament-date")
    public List<Member> searchByTournamentStartDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        return memberService.searchByTournamentStartDate(startDate);
    }
}