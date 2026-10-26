package com.mojodojo.app.organization.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mojodojo.app.organization.domain.model.Organization;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {
}
