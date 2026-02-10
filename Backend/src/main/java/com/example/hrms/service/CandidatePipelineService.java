package com.example.hrms.service;

import com.example.hrms.entity.*;
import com.example.hrms.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class CandidatePipelineService {

    private final CandidateRepository candidateRepo;
    private final CandidateStageHistoryRepository historyRepo;

    public CandidatePipelineService(
            CandidateRepository candidateRepo,
            CandidateStageHistoryRepository historyRepo) {
        this.candidateRepo = candidateRepo;
        this.historyRepo = historyRepo;
    }

    public Candidate applyCandidate(Candidate candidate) {
        candidate.setCurrentStatus(CandidateStatus.APPLIED);
        candidate.setAppliedAt(LocalDateTime.now());
        return candidateRepo.save(candidate);
    }

    @SuppressWarnings("null")
	public void moveStage(Long candidateId, CandidateStatus nextStage) {
        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setCurrentStatus(nextStage);
        candidateRepo.save(candidate);

        historyRepo.save(
                new CandidateStageHistory(candidateId, nextStage)
        );
    }
    public void rejectCandidate(Long candidateId) {
        moveStage(candidateId, CandidateStatus.REJECTED);
    }
}
