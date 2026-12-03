package com.mojodojo.app.member.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mojodojo.app.member.domain.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
