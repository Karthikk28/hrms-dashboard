package com.example.hrms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hrms.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
}
