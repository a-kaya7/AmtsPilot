package com.amtspilot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amtspilot.model.Dokument;

@Repository
public interface DokumentRepository extends JpaRepository<Dokument, Long> {

	
}
