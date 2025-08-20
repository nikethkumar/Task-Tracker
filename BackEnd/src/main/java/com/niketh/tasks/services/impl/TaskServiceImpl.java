package com.niketh.tasks.services.impl;

import com.niketh.tasks.domain.entities.Task;
import com.niketh.tasks.domain.entities.TaskList;
import com.niketh.tasks.domain.entities.TaskPriority;
import com.niketh.tasks.domain.entities.TaskStatus;
import com.niketh.tasks.repositories.TaskListRepository;
import com.niketh.tasks.repositories.TaskRepository;
import com.niketh.tasks.services.TaskService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    public TaskServiceImpl(TaskListRepository taskListRepository, TaskRepository taskRepository) {
        this.taskListRepository = taskListRepository;
        this.taskRepository = taskRepository;
    }

    private final TaskListRepository taskListRepository;

    private final TaskRepository taskRepository;

    @Override
    public List<Task> listTask(UUID tasksListId) {
        return taskRepository.findByTaskList_Id(tasksListId);
    }

    @Transactional
    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(task.getId() != null){
            throw new IllegalArgumentException("Task already has an ID");
        }
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task must have title");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList tasklist = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task list id"));

        LocalDateTime localDateTime = LocalDateTime.now();
        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                taskStatus,
                task.getDueDate(),
                taskPriority,
                localDateTime,
                localDateTime,
                tasklist
        );

        return taskRepository.save(taskToSave);
    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskList_IdAndId(taskListId, taskId);
    }

    @Transactional
    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        if(task.getId() == null){
            throw new IllegalArgumentException("Task must have id");
        }
        if(!Objects.equals(taskId, task.getId())){
            throw new IllegalArgumentException("Task Id do not match");
        }
        if(task.getPriority() == null) {
            throw new IllegalArgumentException("Task must have valid priority");
        }
        if(task.getStatus() == null) {
            throw new IllegalArgumentException("Task must have valid status");
        }

        Task existingTask = taskRepository.findByTaskList_IdAndId(taskListId, taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        taskRepository.deleteByTaskList_IdAndId(taskListId, taskId);
    }

}
