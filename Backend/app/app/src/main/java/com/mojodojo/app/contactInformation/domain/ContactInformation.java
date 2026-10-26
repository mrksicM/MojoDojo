package com.mojodojo.app.contactInformation.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public record ContactInformation(
        String address,
        String addressNumber,
        String city,
        String country,
        String email,
        String phoneNumber) {
}
