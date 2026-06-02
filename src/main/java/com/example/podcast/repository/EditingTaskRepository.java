package com.example.podcast.repository;

import com.example.podcast.entity.EditingTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EditingTaskRepository extends JpaRepository<EditingTask, Long> {
    List<EditingTask> findByEpisodeId(Long episodeId);
}
