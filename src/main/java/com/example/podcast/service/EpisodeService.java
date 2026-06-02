package com.example.podcast.service;

import com.example.podcast.entity.Episode;
import com.example.podcast.repository.EpisodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EpisodeService {

    private final EpisodeRepository episodeRepository;

    @Autowired
    public EpisodeService(EpisodeRepository episodeRepository) {
        this.episodeRepository = episodeRepository;
    }

    public List<Episode> getAllEpisodes() {
        return episodeRepository.findAllWithAssociations();
    }

    public List<Episode> getEpisodesBySeasonId(Long seasonId) {
        return episodeRepository.findBySeasonIdWithAssociations(seasonId);
    }

    public Optional<Episode> getEpisodeById(Long id) {
        return episodeRepository.findByIdWithAssociations(id);
    }

    public Episode createEpisode(Episode episode) {
        return episodeRepository.save(episode);
    }

    public Episode updateEpisode(Long id, Episode episodeDetails) {
        Episode episode = episodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Episode not found"));
        episode.setTitle(episodeDetails.getTitle());
        episode.setSeasonId(episodeDetails.getSeasonId());
        episode.setEpisodeNumber(episodeDetails.getEpisodeNumber());
        episode.setDescription(episodeDetails.getDescription());
        episode.setStatus(episodeDetails.getStatus());
        episode.setScript(episodeDetails.getScript());
        episode.setDuration(episodeDetails.getDuration());
        episode.setReleaseDate(episodeDetails.getReleaseDate());
        return episodeRepository.save(episode);
    }

    public void deleteEpisode(Long id) {
        episodeRepository.deleteById(id);
    }

    public long countEpisodes() {
        return episodeRepository.count();
    }

    public long countPublishedEpisodes() {
        return episodeRepository.countByStatus("published");
    }
}
