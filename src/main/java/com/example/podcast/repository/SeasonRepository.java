package com.example.podcast.repository;

import com.example.podcast.entity.Season;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeasonRepository extends JpaRepository<Season, Long> {
    @Query("SELECT s FROM Season s LEFT JOIN FETCH s.episodes")
    List<Season> findAllWithEpisodes();

    @Query("SELECT s FROM Season s LEFT JOIN FETCH s.episodes WHERE s.id = :id")
    Optional<Season> findByIdWithEpisodes(Long id);
}
