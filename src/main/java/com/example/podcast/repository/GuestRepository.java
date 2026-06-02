package com.example.podcast.repository;

import com.example.podcast.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    @Query("SELECT g FROM Guest g LEFT JOIN FETCH g.episodes WHERE g.id = :id")
    Optional<Guest> findByIdWithEpisodes(Long id);
}
