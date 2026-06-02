package com.example.podcast.controller;

import com.example.podcast.entity.EditingTask;
import com.example.podcast.service.EditingTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/editing-tasks")
public class EditingTaskController {

    private final EditingTaskService editingTaskService;

    @Autowired
    public EditingTaskController(EditingTaskService editingTaskService) {
        this.editingTaskService = editingTaskService;
    }

    @GetMapping
    public ResponseEntity<List<EditingTask>> getAllEditingTasks(@RequestParam(required = false) Long episodeId) {
        if (episodeId != null) {
            return ResponseEntity.ok(editingTaskService.getEditingTasksByEpisodeId(episodeId));
        }
        return ResponseEntity.ok(editingTaskService.getAllEditingTasks());
    }

    @PostMapping
    public ResponseEntity<EditingTask> createEditingTask(@RequestBody EditingTask editingTask) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(editingTaskService.createEditingTask(editingTask));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEditingTask(@PathVariable Long id, @RequestBody EditingTask editingTask) {
        try {
            return ResponseEntity.ok(editingTaskService.updateEditingTask(id, editingTask));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Editing task not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEditingTask(@PathVariable Long id) {
        editingTaskService.deleteEditingTask(id);
        return ResponseEntity.ok(Map.of("message", "Editing task deleted"));
    }
}
