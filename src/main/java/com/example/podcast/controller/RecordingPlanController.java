package com.example.podcast.controller;

import com.example.podcast.entity.RecordingPlan;
import com.example.podcast.service.RecordingPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recording-plans")
public class RecordingPlanController {

    private final RecordingPlanService recordingPlanService;

    @Autowired
    public RecordingPlanController(RecordingPlanService recordingPlanService) {
        this.recordingPlanService = recordingPlanService;
    }

    @GetMapping
    public ResponseEntity<List<RecordingPlan>> getAllRecordingPlans(@RequestParam(required = false) Long episodeId) {
        if (episodeId != null) {
            return ResponseEntity.ok(recordingPlanService.getRecordingPlansByEpisodeId(episodeId));
        }
        return ResponseEntity.ok(recordingPlanService.getAllRecordingPlans());
    }

    @PostMapping
    public ResponseEntity<RecordingPlan> createRecordingPlan(@RequestBody RecordingPlan recordingPlan) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(recordingPlanService.createRecordingPlan(recordingPlan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecordingPlan(@PathVariable Long id, @RequestBody RecordingPlan recordingPlan) {
        try {
            return ResponseEntity.ok(recordingPlanService.updateRecordingPlan(id, recordingPlan));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Recording plan not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteRecordingPlan(@PathVariable Long id) {
        recordingPlanService.deleteRecordingPlan(id);
        return ResponseEntity.ok(Map.of("message", "Recording plan deleted"));
    }
}
