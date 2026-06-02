package com.example.podcast.repository;

import com.example.podcast.entity.RecordingPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordingPlanRepository extends JpaRepository<RecordingPlan, Long> {
    List<RecordingPlan> findByEpisodeId(Long episodeId);
}
