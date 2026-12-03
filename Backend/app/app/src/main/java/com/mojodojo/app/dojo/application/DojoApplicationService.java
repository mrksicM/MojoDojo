package com.mojodojo.app.dojo.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mojodojo.app.dojo.domain.model.Dojo;
import com.mojodojo.app.dojo.domain.repository.DojoRepository;
import com.mojodojo.app.dojo.presentation.DojoDTO;

@Service
public class DojoApplicationService {
    private final DojoRepository repository;

    public DojoApplicationService(DojoRepository repository) {
        this.repository = repository;
    }

    public Dojo create(DojoDTO request) {
        Dojo dojo = new Dojo(
                request.name(),
                request.info(),
                request.contactInformation());

        return repository.save(dojo);
    }

    public List<Dojo> getAll() {
        return repository.findAll();
    }

    public Dojo getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dojo not found with id: " + id));
    }

    public Dojo update(Long id, DojoDTO request) {
        Dojo dojo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dojo not found with id: " + id));

        dojo.setName(request.name());
        dojo.setInfo(request.info());
        dojo.setContactInformation(request.contactInformation());

        return repository.save(dojo);
    }

    public void delete(Long id) {
        Dojo dojo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dojo not found with id: " + id));

        repository.delete(dojo);
    }
}
