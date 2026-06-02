package com.example.podcast.service;

import com.example.podcast.entity.RecordingPlan;
import com.example.podcast.repository.RecordingPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecordingPlanService {

    private final RecordingPlanRepository recordingPlanRepository;

    @Autowired
    public RecordingPlanService(RecordingPlanRepository recordingPlanRepository) {
        this.recordingPlanRepository = recordingPlanRepository;
    }

    public List<RecordingPlan> getAllRecordingPlans() {
        return recordingPlanRepository.findAll();
    }

    public List<RecordingPlan> getRecordingPlansByEpisodeId(Long episodeId) {
        return recordingPlanRepository.findByEpisodeId(episodeId);
    }

    public Optional<RecordingPlan> getRecordingPlanById(Long id) {
        return recordingPlanRepository.findById(id);
    }

    public RecordingPlan createRecordingPlan(RecordingPlan recordingPlan) {
        return recordingPlanRepository.save(recordingPlan);
    }

    public RecordingPlan updateRecordingPlan(Long id, RecordingPlan recordingPlanDetails) {
        RecordingPlan recordingPlan = recordingPlanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recording plan not found"));
        recordingPlan.setTitle(recordingPlanDetails.getTitle());
        recordingPlan.setEpisodeId(recordingPlanDetails.getEpisodeId());
        recordingPlan.setDescription(recordingPlanDetails.getDescription());
        recordingPlan.setStartTime(recordingPlanDetails.getStartTime());
        recordingPlan.setEndTime(recordingPlanDetails.getEndTime());
        recordingPlan.setLocation(recordingPlanDetails.getLocation());
        recordingPlan.setStatus(recordingPlanDetails.getStatus());
        recordingPlan.setNotes(recordingPlanDetails.getNotes());
        return recordingPlanRepository.save(recordingPlan);
    }

    public void deleteRecordingPlan(Long id) {
        recordingPlanRepository.deleteById(id);
    }
}
