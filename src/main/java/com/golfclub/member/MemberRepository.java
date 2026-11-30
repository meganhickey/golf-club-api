package com.golfclub.member;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDate;

public interface MemberRepository extends CrudRepository<Member, Long> {

    List<Member> findByNameContainingIgnoreCase(String name);

    List<Member> findByMembershipTypeIgnoreCase(String membershipType);

    List<Member> findByPhoneNumber(String phoneNumber);

    @Query("SELECT DISTINCT m FROM Tournament t JOIN t.participatingMembers m WHERE t.startDate = :startDate")
    List<Member> findByTournamentStartDate(@Param("startDate") LocalDate startDate);
}