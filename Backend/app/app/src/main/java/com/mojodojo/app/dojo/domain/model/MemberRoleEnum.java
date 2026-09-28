package com.mojodojo.app.dojo.domain.model;

public enum MemberRoleEnum {
    DOJOCHO("Dojo Cho"),
    PRESIDENT("Organization President"),
    ADMINASSIST("Administration Assistant");

    private final String role;
    MemberRoleEnum(String role) { this.role = role; }
    public String getRole() { return role; }
}
