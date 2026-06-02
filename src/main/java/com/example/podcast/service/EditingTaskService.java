package com.example.podcast.service;

import com.example.podcast.entity.EditingTask;
import com.example.podcast.repository.EditingTaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EditingTaskService {

    private final EditingTaskRepository editingTaskRepository;

    @Autowired
    public EditingTaskService(EditingTaskRepository editingTaskRepository) {
        this.editingTaskRepository = editingTaskRepository;
    }

    public List<EditingTask> getAllEditingTasks() {
        return editingTaskRepository.findAll();
    }

    public List<EditingTask> getEditingTasksByEpisodeId(Long episodeId) {
        return editingTaskRepository.findByEpisodeId(episodeId);
    }

    public Optional<EditingTask> getEditingTaskById(Long id) {
        return editingTaskRepository.findById(id);
    }

    public EditingTask createEditingTask(EditingTask editingTask) {
        return editingTaskRepository.save(editingTask);
    }

    public EditingTask updateEditingTask(Long id, EditingTask editingTaskDetails) {
        EditingTask editingTask = editingTaskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editing task not found"));
        editingTask.setTitle(editingTaskDetails.getTitle());
        editingTask.setEpisodeId(editingTaskDetails.getEpisodeId());
        editingTask.setDescription(editingTaskDetails.getDescription());
        editingTask.setStatus(editingTaskDetails.getStatus());
        editingTask.setPriority(editingTaskDetails.getPriority());
        editingTask.setDueDate(editingTaskDetails.getDueDate());
        editingTask.setAssignee(editingTaskDetails.getAssignee());
        return editingTaskRepository.save(editingTask);
    }

    public void deleteEditingTask(Long id) {
        editingTaskRepository.deleteById(id);
    }
}
