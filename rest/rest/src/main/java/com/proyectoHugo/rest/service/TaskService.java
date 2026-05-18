package com.proyectoHugo.rest.service;

import com.proyectoHugo.rest.dto.EditTaskDto;
import com.proyectoHugo.rest.error.TaskNotFoundException;
import com.proyectoHugo.rest.model.Task;
import com.proyectoHugo.rest.repos.TaskRepository;
import com.proyectoHugo.rest.users.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task save(EditTaskDto cmd, User author) {
        return taskRepository.save(Task.builder()
                .title(cmd.title())
                .description(cmd.description())
                .deadline(cmd.deadline())
                .author(author)
                .build());
    }

    public Task edit(EditTaskDto cmd, Long id) {
        return taskRepository.findById(id).map(t -> {
            t.setTitle(cmd.title());
            t.setDescription(cmd.description());
            t.setDeadline(cmd.deadline());
            return taskRepository.save(t);
        }).orElseThrow(() -> new TaskNotFoundException(id));
    }

    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }
}