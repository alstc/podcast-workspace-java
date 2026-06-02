package com.example.podcast.repository;

import com.example.podcast.entity.SponsorSegment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SponsorSegmentRepository extends JpaRepository<SponsorSegment, Long> {
    List<SponsorSegment> findByEpisodeId(Long episodeId);
}
