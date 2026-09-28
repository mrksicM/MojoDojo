package com.mojodojo.app.dojo.domain.model;

import java.util.List;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.member.domain.model.Member;
import com.mojodojo.app.organization.domain.model.Organization;

public class Dojo {

    // Fields

    // Dojo Information
    public String id;
    public String name;
    public String dojoChoId;
    public Member dojoCho;
    public String info;

    // Dojo Relationships
    public String organizationId;
    public Organization organization;
    public List<String> memberIds;
    public List<Member> members;

    // Contact Information
    public ContactInformation contactInformation;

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

    public String getDojoChoId() {
        return dojoChoId;
    }

    public void setDojoChoId(String dojoChoId) {
        this.dojoChoId = dojoChoId;
    }

    public Member getDojoCho() {
        return dojoCho;
    }

    public void setDojoCho(Member dojoCho) {
        this.dojoCho = dojoCho;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public List<String> getMemberIds() {
        return memberIds;
    }

    public void setMemberIds(List<String> memberIds) {
        this.memberIds = memberIds;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public ContactInformation getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(ContactInformation contactInformation) {
        this.contactInformation = contactInformation;
    }

    // Default Constructor
    public Dojo() {
    }

    // Parameterized Constructor
    public Dojo(String id, String name, String dojoChoId, Member dojoCho, String organizationId,
            Organization organization, List<String> memberIds, List<Member> members, String info,
            ContactInformation contactInformation) {
        this.id = id;
        this.name = name;
        this.dojoChoId = dojoChoId;
        this.dojoCho = dojoCho;
        this.organizationId = organizationId;
        this.organization = organization;
        this.memberIds = memberIds;
        this.members = members;
        this.info = info;
        this.contactInformation = contactInformation;
    }

    // toString method
    @Override
    public String toString() {
        return "Dojo [id=" + id + ", name=" + name + ", dojoChoId=" + dojoChoId + ", dojoCho=" + dojoCho
                + ", organizationId=" + organizationId + ", organization=" + organization + ", memberIds=" + memberIds
                + ", members=" + members + ", info=" + info + ", contactInformation=" + contactInformation + "]";
    }
}
