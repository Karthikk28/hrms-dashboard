package com.example.hrms.controller;

import com.example.hrms.entity.*;
import com.example.hrms.service.CandidatePipelineService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "http://localhost:3000")
public class CandidateController {

    private final CandidatePipelineService service;

    public CandidateController(CandidatePipelineService service) {
        this.service = service;
    }

    @PostMapping("/apply")
    public Candidate applyCandidate(@RequestBody Candidate candidate) {
        return service.applyCandidate(candidate);
    }

    @PostMapping("/{id}/move/{stage}")
    public void moveStage(
            @PathVariable Long id,
            @PathVariable CandidateStatus stage) {
        service.moveStage(id, stage);
    }

    @PostMapping("/{id}/reject")
    public void rejectCandidate(@PathVariable Long id) {
        service.rejectCandidate(id);
    }
}
