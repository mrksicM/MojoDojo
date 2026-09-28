package com.mojodojo.app.organization.domain.model;

import java.util.List;

import com.mojodojo.app.contactInformation.domain.ContactInformation;
import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.member.domain.model.Member;

public class Organization {

    // Fields

    // Organization Information
    public String id;
    public String name;
    public String info;

    // Organization Relationships
    public String organizationHeadId;
    public Member organizationHead;
    public List<String> dojoIds;
    public List<Dojo> dojos;
    // public String organizationTopId;
    // public Organization organizationTop;
    // public List<String> organizationSubIds;
    // public List<Organization> organizationSub;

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

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getOrganizationHeadId() {
        return organizationHeadId;
    }

    public void setOrganizationHeadId(String organizationHeadId) {
        this.organizationHeadId = organizationHeadId;
    }

    public Member getOrganizationHead() {
        return organizationHead;
    }

    public void setOrganizationHead(Member organizationHead) {
        this.organizationHead = organizationHead;
    }

    public List<Dojo> getDojos() {
        return dojos;
    }

    public void setDojos(List<Dojo> dojos) {
        this.dojos = dojos;
    }

    public ContactInformation getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(ContactInformation contactInformation) {
        this.contactInformation = contactInformation;
    }

    // Default constructor
    public Organization() {
    }

    // Parameterized constructor
    public Organization(String id, String name, String info, String organizationHeadId, Member organizationHead,
            List<String> dojoIds, List<Dojo> dojos, ContactInformation contactInformation) {
        this.id = id;
        this.name = name;
        this.info = info;
        this.organizationHeadId = organizationHeadId;
        this.organizationHead = organizationHead;
        this.dojoIds = dojoIds;
        this.dojos = dojos;
        this.contactInformation = contactInformation;
    }

    // toString method
    @Override
    public String toString() {
        return "Organization [id=" + id + ", name=" + name + ", info=" + info + ", organizationHeadId="
                + organizationHeadId + ", organizationHead=" + organizationHead + ", dojoIds=" + dojoIds + ", dojos="
                + dojos + ", contactInformation=" + contactInformation + "]";
    }
}
