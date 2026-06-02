package com.example.podcast.controller;

import com.example.podcast.entity.Episode;
import com.example.podcast.service.EpisodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/episodes")
public class EpisodeController {

    private final EpisodeService episodeService;

    @Autowired
    public EpisodeController(EpisodeService episodeService) {
        this.episodeService = episodeService;
    }

    @GetMapping
    public ResponseEntity<List<Episode>> getAllEpisodes(@RequestParam(required = false) Long seasonId) {
        if (seasonId != null) {
            return ResponseEntity.ok(episodeService.getEpisodesBySeasonId(seasonId));
        }
        return ResponseEntity.ok(episodeService.getAllEpisodes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEpisodeById(@PathVariable Long id) {
        return episodeService.getEpisodeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Episode not found")));
    }

    @PostMapping
    public ResponseEntity<Episode> createEpisode(@RequestBody Episode episode) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(episodeService.createEpisode(episode));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEpisode(@PathVariable Long id, @RequestBody Episode episode) {
        try {
            return ResponseEntity.ok(episodeService.updateEpisode(id, episode));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Episode not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEpisode(@PathVariable Long id) {
        episodeService.deleteEpisode(id);
        return ResponseEntity.ok(Map.of("message", "Episode deleted"));
    }
}
