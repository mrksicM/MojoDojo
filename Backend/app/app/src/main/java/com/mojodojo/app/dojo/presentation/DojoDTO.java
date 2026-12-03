package com.mojodojo.app.dojo.presentation;

import com.mojodojo.app.contactInformation.domain.ContactInformation;

public record DojoDTO(
        String name,
        String info,
        ContactInformation contactInformation) {

}
