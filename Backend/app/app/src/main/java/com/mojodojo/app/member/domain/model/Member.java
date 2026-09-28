package com.mojodojo.app.member.domain.model;

import java.time.LocalDateTime;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.dojo.domain.model.MemberRoleEnum;
import com.mojodojo.app.dojo.domain.model.MonthlyFeeEnum;

public class Member {

    // Fields

    // Personal Information
    public String id;
    public String firstName;
    public String lastName;
    public LocalDateTime dateOfBirth;

    // Contact Information
    public ContactInformation contactInformation;

    // Member Relationships
    public String dojoId;
    public Dojo dojo;

    // Membership Information
    public String registrationId;
    public String beltColor;
    public String beltLevel;
    public MonthlyFeeEnum monthlyFee;
    public MemberRoleEnum memberRole;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public ContactInformation getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(ContactInformation contactInformation) {
        this.contactInformation = contactInformation;
    }

    public String getDojoId() {
        return dojoId;
    }

    public void setDojoId(String dojoId) {
        this.dojoId = dojoId;
    }

    public Dojo getDojo() {
        return dojo;
    }

    public void setDojo(Dojo dojo) {
        this.dojo = dojo;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getBeltColor() {
        return beltColor;
    }

    public void setBeltColor(String beltColor) {
        this.beltColor = beltColor;
    }

    public String getBeltLevel() {
        return beltLevel;
    }

    public void setBeltLevel(String beltLevel) {
        this.beltLevel = beltLevel;
    }

    public MonthlyFeeEnum getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(MonthlyFeeEnum monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public MemberRoleEnum getMemberRole() {
        return memberRole;
    }

    public void setMemberRole(MemberRoleEnum memberRole) {
        this.memberRole = memberRole;
    }

    // Default Constructor
    public Member() {
    }

    // Parameterized Constructor
    public Member(String id, String firstName, String lastName, LocalDateTime dateOfBirth,
            ContactInformation contactInformation, String dojoId, Dojo dojo, String registrationId, String beltColor,
            String beltLevel, MonthlyFeeEnum monthlyFee, MemberRoleEnum memberRole) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.contactInformation = contactInformation;
        this.dojoId = dojoId;
        this.dojo = dojo;
        this.registrationId = registrationId;
        this.beltColor = beltColor;
        this.beltLevel = beltLevel;
        this.monthlyFee = monthlyFee;
        this.memberRole = memberRole;
    }

    // toString method
    @Override
    public String toString() {
        return "Member [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", dateOfBirth="
                + dateOfBirth + ", contactInformation=" + contactInformation + ", dojoId=" + dojoId + ", dojo=" + dojo
                + ", registrationId=" + registrationId + ", beltColor=" + beltColor + ", beltLevel=" + beltLevel
                + ", monthlyFee=" + monthlyFee + "]";
    }
}
