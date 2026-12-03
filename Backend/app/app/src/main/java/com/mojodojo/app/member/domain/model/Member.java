package com.mojodojo.app.member.domain.model;

import java.time.LocalDateTime;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.dojo.domain.model.MemberRoleEnum;
import com.mojodojo.app.dojo.domain.model.MonthlyFeeEnum;
import com.mojodojo.app.event.domain.model.Event;
import com.mojodojo.app.organization.domain.model.Organization;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Member entity in the application.
 */
@Entity
@Table(name = "members")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@Builder // Generates a builder pattern for creating instances.
public class Member {

    // Fields

    // Personal Information
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    public Long id;
    public String firstName;
    public String lastName;
    public LocalDateTime dateOfBirth;

    // Contact Information
    @Embedded
    public ContactInformation contactInformation;

    // Membership Information
    public String registrationId;
    public String beltColor;
    public String beltLevel;
    public MonthlyFeeEnum monthlyFee;
    public MemberRoleEnum memberRole;

    // Member Relationships
    // reflects the member's dojo
    @ManyToOne
    @JoinColumn(name = "dojoId")
    public Dojo dojo;
    // reflects the member's dojo as a lead instructor or chief instructor
    @OneToOne(mappedBy = "dojoCho")
    private Dojo ledDojo;
    // reflects the member's organization as a head member
    @OneToOne(mappedBy = "organizationHead")
    private Organization ledOrganization;
    // reflects the member's events as a host
    @ManyToOne
    @JoinColumn(name = "eventHostId")
    public Event hostedEvent;
    // reflects the member's events as an organizer
    @ManyToOne
    @JoinColumn(name = "eventOrganizerId")
    public Event organizedEvent;
    // reflects the member's events as a participant
    @ManyToOne
    @JoinColumn(name = "eventParticipantId")
    public Event participatedEvent;

    public Member(String firstName, String lastName, LocalDateTime dateOfBirth, ContactInformation contactInformation,
            String registrationId, String beltColor, String beltLevel, MonthlyFeeEnum monthlyFee,
            MemberRoleEnum memberRole) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.contactInformation = contactInformation;
        this.registrationId = registrationId;
        this.beltColor = beltColor;
        this.beltLevel = beltLevel;
        this.monthlyFee = monthlyFee;
        this.memberRole = memberRole;
    }
}
