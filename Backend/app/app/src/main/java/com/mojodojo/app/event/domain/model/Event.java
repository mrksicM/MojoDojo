package com.mojodojo.app.event.domain.model;

import java.time.LocalDateTime;
import java.util.List;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.member.domain.model.Member;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a Event entity in the application.
 */
@Entity
@Table(name = "events")
@Data // Generates getters, setters, toString, equals, and hashCode methods.
@NoArgsConstructor // Generates a no-args constructor.
@AllArgsConstructor // Generates a constructor with all arguments.
@Builder // Generates a builder pattern for creating instances.
public class Event {

    // Fields
    // Event Information
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    public Long id;
    public String name;
    public String info;
    public LocalDateTime startDate;
    public LocalDateTime endDate;
    public List<Integer> eventFees;

    @Embedded
    public ContactInformation contactInformation;

    // Event Relationships
    // reflects the event's host members
    @OneToMany(mappedBy = "hostedEvent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Member> eventHosts;
    // reflects the event's organizing members
    @OneToMany(mappedBy = "organizedEvent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Member> eventOrganizers;
    // reflects the event's participating members
    @OneToMany(mappedBy = "participatedEvent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Member> eventParticipantsList;

    public Event(String name, String info, LocalDateTime startDate, LocalDateTime endDate, List<Integer> eventFees) {
        this.name = name;
        this.info = info;
        this.startDate = startDate;
        this.endDate = endDate;
        this.eventFees = eventFees;
    }
}
