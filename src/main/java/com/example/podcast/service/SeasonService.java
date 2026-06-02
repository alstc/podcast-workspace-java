package com.example.podcast.service;

import com.example.podcast.entity.Season;
import com.example.podcast.repository.SeasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeasonService {

    private final SeasonRepository seasonRepository;

    @Autowired
    public SeasonService(SeasonRepository seasonRepository) {
        this.seasonRepository = seasonRepository;
    }

    public List<Season> getAllSeasons() {
        return seasonRepository.findAllWithEpisodes();
    }

    public Optional<Season> getSeasonById(Long id) {
        return seasonRepository.findByIdWithEpisodes(id);
    }

    public Season createSeason(Season season) {
        return seasonRepository.save(season);
    }

    public Season updateSeason(Long id, Season seasonDetails) {
        Season season = seasonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Season not found"));
        season.setTitle(seasonDetails.getTitle());
        season.setDescription(seasonDetails.getDescription());
        season.setStatus(seasonDetails.getStatus());
        return seasonRepository.save(season);
    }

    public void deleteSeason(Long id) {
        seasonRepository.deleteById(id);
    }

    public long countSeasons() {
        return seasonRepository.count();
    }
}
