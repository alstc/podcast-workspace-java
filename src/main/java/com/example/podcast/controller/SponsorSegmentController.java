package com.example.podcast.controller;

import com.example.podcast.entity.SponsorSegment;
import com.example.podcast.service.SponsorSegmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sponsor-segments")
public class SponsorSegmentController {

    private final SponsorSegmentService sponsorSegmentService;

    @Autowired
    public SponsorSegmentController(SponsorSegmentService sponsorSegmentService) {
        this.sponsorSegmentService = sponsorSegmentService;
    }

    @GetMapping
    public ResponseEntity<List<SponsorSegment>> getAllSponsorSegments(@RequestParam(required = false) Long episodeId) {
        if (episodeId != null) {
            return ResponseEntity.ok(sponsorSegmentService.getSponsorSegmentsByEpisodeId(episodeId));
        }
        return ResponseEntity.ok(sponsorSegmentService.getAllSponsorSegments());
    }

    @PostMapping
    public ResponseEntity<SponsorSegment> createSponsorSegment(@RequestBody SponsorSegment sponsorSegment) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sponsorSegmentService.createSponsorSegment(sponsorSegment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSponsorSegment(@PathVariable Long id, @RequestBody SponsorSegment sponsorSegment) {
        try {
            return ResponseEntity.ok(sponsorSegmentService.updateSponsorSegment(id, sponsorSegment));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Sponsor segment not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteSponsorSegment(@PathVariable Long id) {
        sponsorSegmentService.deleteSponsorSegment(id);
        return ResponseEntity.ok(Map.of("message", "Sponsor segment deleted"));
    }
}
