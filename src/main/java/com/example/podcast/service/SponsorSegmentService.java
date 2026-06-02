package com.example.podcast.service;

import com.example.podcast.entity.SponsorSegment;
import com.example.podcast.repository.SponsorSegmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SponsorSegmentService {

    private final SponsorSegmentRepository sponsorSegmentRepository;

    @Autowired
    public SponsorSegmentService(SponsorSegmentRepository sponsorSegmentRepository) {
        this.sponsorSegmentRepository = sponsorSegmentRepository;
    }

    public List<SponsorSegment> getAllSponsorSegments() {
        return sponsorSegmentRepository.findAll();
    }

    public List<SponsorSegment> getSponsorSegmentsByEpisodeId(Long episodeId) {
        return sponsorSegmentRepository.findByEpisodeId(episodeId);
    }

    public Optional<SponsorSegment> getSponsorSegmentById(Long id) {
        return sponsorSegmentRepository.findById(id);
    }

    public SponsorSegment createSponsorSegment(SponsorSegment sponsorSegment) {
        return sponsorSegmentRepository.save(sponsorSegment);
    }

    public SponsorSegment updateSponsorSegment(Long id, SponsorSegment sponsorSegmentDetails) {
        SponsorSegment sponsorSegment = sponsorSegmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sponsor segment not found"));
        sponsorSegment.setTitle(sponsorSegmentDetails.getTitle());
        sponsorSegment.setEpisodeId(sponsorSegmentDetails.getEpisodeId());
        sponsorSegment.setSponsorName(sponsorSegmentDetails.getSponsorName());
        sponsorSegment.setContent(sponsorSegmentDetails.getContent());
        sponsorSegment.setStartTime(sponsorSegmentDetails.getStartTime());
        sponsorSegment.setEndTime(sponsorSegmentDetails.getEndTime());
        sponsorSegment.setStatus(sponsorSegmentDetails.getStatus());
        return sponsorSegmentRepository.save(sponsorSegment);
    }

    public void deleteSponsorSegment(Long id) {
        sponsorSegmentRepository.deleteById(id);
    }
}
