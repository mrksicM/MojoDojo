package com.mojodojo.app.contactInformation.domain;

public record ContactInformation(
    String address,
    String addressNumber,
    String city,
    String country,
    String email,
    String phoneNumber
) {}
