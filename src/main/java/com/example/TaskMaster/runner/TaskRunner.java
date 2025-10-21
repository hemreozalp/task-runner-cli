package com.example.TaskMaster.runner;

import com.example.TaskMaster.service.TaskService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TaskRunner implements CommandLineRunner {

    private final TaskService taskService;

    public TaskRunner(TaskService taskService) {
        this.taskService = taskService;
    }

    @Override
    public void run(String... args) {
        if (args.length == 0) {
            System.out.println("Commands: add/list/delete/report");
            return;
        }

        switch (args[0]) {
            case "add" -> taskService.addTask(args[1]);
            case "list" -> taskService.listTasks();
            case "delete" -> taskService.deleteTask(Integer.parseInt(args[1]));
            case "report" -> taskService.report();
            default -> System.out.println("Invalid command");
        }
    }
}
