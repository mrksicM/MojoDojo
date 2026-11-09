package com.mojodojo.app.organization.presentation;

import com.mojodojo.app.contactInformation.domain.ContactInformation;

public record OrganizationDTO(
        String name,
        String info,
        ContactInformation contactInformation) {

}
