package com.mojodojo.app.organization.domain.model;

import java.util.List;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.member.domain.model.Member;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Organization entity in the application.
 */
@Entity
@Table(name = "organizations")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@Builder // Generates a builder pattern for creating instances.
public class Organization {

    // Fields

    // Organization Information
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    public Long id;
    public String name;
    public String info;

    // Contact Information
    @Embedded
    public ContactInformation contactInformation;

    // Organization Relationships
    // reflects the organization's head member
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "organizationHead", referencedColumnName = "id")
    public Member organizationHead;
    // reflects the organization's dojos
    @OneToMany(mappedBy = "organization", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Dojo> dojos;

    // public String organizationTopId;
    // public Organization organizationTop;
    // public List<String> organizationSubIds;
    // public List<Organization> organizationSub;

    public Organization(String name, String info, ContactInformation contactInformation) {
        this.name = name;
        this.info = info;
        this.contactInformation = contactInformation;
    }
}
