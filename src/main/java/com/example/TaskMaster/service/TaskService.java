package com.example.TaskMaster.service;

import com.example.TaskMaster.model.Task;
import com.example.TaskMaster.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TaskService {

    private final TaskRepository repo;
    //For not using auto increment in Task model
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public void addTask(String description) {
        int id = idGenerator.getAndIncrement();
        repo.save(new Task(id, description));
        System.out.println("Task added: " + description);
    }

    public void listTasks() {
        List<Task> tasks = repo.findAll();
        if (tasks.isEmpty()) {
            System.out.println("Task not found.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    public void deleteTask(int id) {
        repo.deleteById(id);
        System.out.println("Task deleted: " + id);
    }

    public void report() {
        List<Task> tasks = repo.findAll();
        System.out.println("Total task number: " + tasks.size());
    }
}
