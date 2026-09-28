package com.mojodojo.app.event.domain.model;

import java.time.LocalDateTime;
import java.util.List;

import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.member.domain.model.Member;
import com.mojodojo.app.organization.domain.model.Organization;

public class Event {

    // Fields

    // Event Information
    public String id;
    public String name;
    public String info;
    public LocalDateTime startDate;
    public LocalDateTime endDate;
    public List<Integer> eventFees;

    // Event Relationships
    public List<String> eventHostIds;
    public List<Member> eventHost;
    public List<String> eventOrganizerIds;
    public List<Member> eventOrganizersList;
    public String eventDojoId;
    public Dojo eventDojo;
    public String eventOrganizationId;
    public Organization eventOrganization;
    public List<String> eventParticipantIds;
    public List<Member> eventParticipantsList;

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public List<Integer> getEventFees() {
        return eventFees;
    }

    public void setEventFees(List<Integer> eventFees) {
        this.eventFees = eventFees;
    }

    public List<String> getEventHostIds() {
        return eventHostIds;
    }

    public void setEventHostIds(List<String> eventHostIds) {
        this.eventHostIds = eventHostIds;
    }

    public List<Member> getEventHost() {
        return eventHost;
    }

    public void setEventHost(List<Member> eventHost) {
        this.eventHost = eventHost;
    }

    public List<String> getEventOrganizerIds() {
        return eventOrganizerIds;
    }

    public void setEventOrganizerIds(List<String> eventOrganizerIds) {
        this.eventOrganizerIds = eventOrganizerIds;
    }

    public List<Member> getEventOrganizersList() {
        return eventOrganizersList;
    }

    public void setEventOrganizersList(List<Member> eventOrganizersList) {
        this.eventOrganizersList = eventOrganizersList;
    }

    public String getEventDojoId() {
        return eventDojoId;
    }

    public void setEventDojoId(String eventDojoId) {
        this.eventDojoId = eventDojoId;
    }

    public Dojo getEventDojo() {
        return eventDojo;
    }

    public void setEventDojo(Dojo eventDojo) {
        this.eventDojo = eventDojo;
    }

    public String getEventOrganizationId() {
        return eventOrganizationId;
    }

    public void setEventOrganizationId(String eventOrganizationId) {
        this.eventOrganizationId = eventOrganizationId;
    }

    public Organization getEventOrganization() {
        return eventOrganization;
    }

    public void setEventOrganization(Organization eventOrganization) {
        this.eventOrganization = eventOrganization;
    }

    public List<String> getEventParticipantIds() {
        return eventParticipantIds;
    }

    public void setEventParticipantIds(List<String> eventParticipantIds) {
        this.eventParticipantIds = eventParticipantIds;
    }

    public List<Member> getEventParticipantsList() {
        return eventParticipantsList;
    }

    public void setEventParticipantsList(List<Member> eventParticipantsList) {
        this.eventParticipantsList = eventParticipantsList;
    }

    // Default Constructor
    public Event() {
    }

    // Parameterized Constructor
    public Event(String id, String name, String info, LocalDateTime startDate, LocalDateTime endDate,
            List<Integer> eventFees, List<String> eventHostIds, List<Member> eventHost, List<String> eventOrganizerIds,
            List<Member> eventOrganizersList, String eventDojoId, Dojo eventDojo, String eventOrganizationId,
            Organization eventOrganization, List<String> eventParticipantIds, List<Member> eventParticipantsList) {
        this.id = id;
        this.name = name;
        this.info = info;
        this.startDate = startDate;
        this.endDate = endDate;
        this.eventFees = eventFees;
        this.eventHostIds = eventHostIds;
        this.eventHost = eventHost;
        this.eventOrganizerIds = eventOrganizerIds;
        this.eventOrganizersList = eventOrganizersList;
        this.eventDojoId = eventDojoId;
        this.eventDojo = eventDojo;
        this.eventOrganizationId = eventOrganizationId;
        this.eventOrganization = eventOrganization;
        this.eventParticipantIds = eventParticipantIds;
        this.eventParticipantsList = eventParticipantsList;
    }

    // toString method
    @Override
    public String toString() {
        return "Event [id=" + id + ", name=" + name + ", info=" + info + ", startDate=" + startDate + ", endDate="
                + endDate + ", eventFees=" + eventFees + ", eventHostIds=" + eventHostIds + ", eventHost=" + eventHost
                + ", eventOrganizerIds=" + eventOrganizerIds + ", eventOrganizersList=" + eventOrganizersList
                + ", eventDojoId=" + eventDojoId + ", eventDojo=" + eventDojo + ", eventOrganizationId="
                + eventOrganizationId + ", eventOrganization=" + eventOrganization + ", eventParticipantIds="
                + eventParticipantIds + ", eventParticipantsList=" + eventParticipantsList + "]";
    }
}
