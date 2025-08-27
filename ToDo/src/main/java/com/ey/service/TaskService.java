package com.ey.service;


import java.util.List;

import com.ey.model.Task;

public interface TaskService {
    Task addTask(Task task);
    List<Task> getAllTasks();
    void deleteTask(Long id);
}