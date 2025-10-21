package com.example.TaskMaster.repository;

import com.example.TaskMaster.model.Task;

import java.util.List;

public interface TaskRepository{
    void save(Task task);
    List<Task> findAll();
    void deleteById(int id);
}
