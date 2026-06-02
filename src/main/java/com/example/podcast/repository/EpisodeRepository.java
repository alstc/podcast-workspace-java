package com.example.podcast.repository;

import com.example.podcast.entity.Episode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode, Long> {
    @Query("SELECT e FROM Episode e LEFT JOIN FETCH e.guests LEFT JOIN FETCH e.recordingPlans LEFT JOIN FETCH e.editingTasks LEFT JOIN FETCH e.sponsorSegments")
    List<Episode> findAllWithAssociations();

    @Query("SELECT e FROM Episode e LEFT JOIN FETCH e.guests LEFT JOIN FETCH e.recordingPlans LEFT JOIN FETCH e.editingTasks LEFT JOIN FETCH e.sponsorSegments WHERE e.seasonId = :seasonId")
    List<Episode> findBySeasonIdWithAssociations(Long seasonId);

    @Query("SELECT e FROM Episode e LEFT JOIN FETCH e.guests LEFT JOIN FETCH e.recordingPlans LEFT JOIN FETCH e.editingTasks LEFT JOIN FETCH e.sponsorSegments WHERE e.id = :id")
    Optional<Episode> findByIdWithAssociations(Long id);

    List<Episode> findBySeasonId(Long seasonId);
    long countByStatus(String status);
}
