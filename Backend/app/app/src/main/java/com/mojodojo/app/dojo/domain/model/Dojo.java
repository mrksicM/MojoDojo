package com.mojodojo.app.dojo.domain.model;

import java.util.List;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.member.domain.model.Member;
import com.mojodojo.app.organization.domain.model.Organization;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Dojo entity in the application.
 */
@Entity
@Table(name = "dojos")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@Builder // Generates a builder pattern for creating instances.
public class Dojo {

    // Fields
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    public Long id;
    public String name;
    public String info;

    // Contact Information
    @Embedded
    public ContactInformation contactInformation;

    // Dojo Relationships
    // reflects the dojo's head instructor or chief instructor
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dojoChoId", referencedColumnName = "id")
    public Member dojoCho;
    // reflects the dojo's organization
    @ManyToOne
    @JoinColumn(name = "organizationId", referencedColumnName = "id")
    public Organization organization;
    // reflects the dojo's members
    @OneToMany(mappedBy = "dojo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Member> members;

    public Dojo(String name, String info, ContactInformation contactInformation) {
        this.name = name;
        this.info = info;
        this.contactInformation = contactInformation;
    }
}
