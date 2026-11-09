package com.mojodojo.app.member.presentation;

import java.time.LocalDateTime;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.dojo.domain.model.MemberRoleEnum;
import com.mojodojo.app.dojo.domain.model.MonthlyFeeEnum;

public record MemberDTO(
        String firstName,
        String lastName,
        LocalDateTime dateOfBirth,
        ContactInformation contactInformation,
        String registrationId,
        String beltColor,
        String beltLevel,
        MonthlyFeeEnum monthlyFee,
        MemberRoleEnum memberRole) {

}
