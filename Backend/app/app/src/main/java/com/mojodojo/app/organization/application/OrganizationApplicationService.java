package com.mojodojo.app.organization.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mojodojo.app.organization.domain.model.Organization;
import com.mojodojo.app.organization.infrastructure.repository.OrganizationRepository;
import com.mojodojo.app.organization.presentation.OrganizationDTO;

@Service
public class OrganizationApplicationService {

    private final OrganizationRepository repository;

    public OrganizationApplicationService(OrganizationRepository repository) {
        this.repository = repository;
    }

    public Organization create(OrganizationDTO request) {
        Organization organization = new Organization(
                request.name(),
                request.info(),
                request.contactInformation());

        return repository.save(organization);
    }

    public List<Organization> getAll() {
        return repository.findAll();
    }

    public Organization getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found with id: " + id));
    }

    public Organization update(Long id, OrganizationDTO request) {
        Organization organization = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found with id: " + id));

        organization.setName(request.name());
        organization.setInfo(request.info());
        organization.setContactInformation(request.contactInformation());

        return repository.save(organization);
    }

    public void delete(Long id) {
        Organization organization = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found with id: " + id));

        repository.delete(organization);
    }
}
