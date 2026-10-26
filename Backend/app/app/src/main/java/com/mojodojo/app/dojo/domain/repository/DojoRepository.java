package com.mojodojo.app.dojo.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mojodojo.app.dojo.domain.model.Dojo;

public interface DojoRepository extends JpaRepository<Dojo, Long> {

}
