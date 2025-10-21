package com.example.TaskMaster.repository.impl;

import com.example.TaskMaster.model.Task;
import com.example.TaskMaster.repository.TaskRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("dev")
public class JsonTaskRepository implements TaskRepository {

    private final File file = new File("tasks.json");
    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<Task> tasks = new ArrayList<>();

    @PostConstruct
    public void load() {
        try {
            if (file.exists()) {
                tasks = objectMapper.readValue(file, new TypeReference<List<Task>>() {});
            }
        } catch (Exception e) {
            System.err.println("JSON loading error: " + e.getMessage());
        }
    }

    @PreDestroy
    public void saveAll() {
        try {
            objectMapper.writeValue(file, tasks);
        } catch (Exception e) {
            System.err.println("JSON writing error: " + e.getMessage());
        }
    }

    public void save(Task task) {
        tasks.add(task);
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public void deleteById(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }
}
