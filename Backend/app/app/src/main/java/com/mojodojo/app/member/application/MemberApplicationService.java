package com.mojodojo.app.member.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mojodojo.app.member.domain.model.Member;
import com.mojodojo.app.member.infrastructure.repository.MemberRepository;
import com.mojodojo.app.member.presentation.MemberDTO;

@Service
public class MemberApplicationService {
    private final MemberRepository repository;

    public MemberApplicationService(MemberRepository repository) {
        this.repository = repository;
    }

    public Member create(MemberDTO request) {
        Member member = new Member(
                request.firstName(),
                request.lastName(),
                request.dateOfBirth(),
                request.contactInformation(),
                request.registrationId(),
                request.beltColor(),
                request.beltLevel(),
                request.monthlyFee(),
                request.memberRole());

        return repository.save(member);
    }

    public List<Member> getAll() {
        return repository.findAll();
    }

    public Member getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    public Member update(Long id, MemberDTO request) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));

        member.setFirstName(request.firstName());
        member.setLastName(request.lastName());
        member.setDateOfBirth(request.dateOfBirth());
        member.setContactInformation(request.contactInformation());
        member.setRegistrationId(request.registrationId());
        member.setBeltColor(request.beltColor());
        member.setBeltLevel(request.beltLevel());
        member.setMonthlyFee(request.monthlyFee());
        member.setMemberRole(request.memberRole());

        return repository.save(member);
    }

    public void delete(Long id) {
        Member member = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));

        repository.delete(member);
    }
}
