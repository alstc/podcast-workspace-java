package com.example.podcast.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final SeasonService seasonService;
    private final EpisodeService episodeService;
    private final GuestService guestService;

    @Autowired
    public DashboardService(SeasonService seasonService, EpisodeService episodeService, GuestService guestService) {
        this.seasonService = seasonService;
        this.episodeService = episodeService;
        this.guestService = guestService;
    }

    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("seasons", seasonService.countSeasons());
        stats.put("episodes", episodeService.countEpisodes());
        stats.put("guests", guestService.countGuests());
        stats.put("published", episodeService.countPublishedEpisodes());
        return stats;
    }
}
