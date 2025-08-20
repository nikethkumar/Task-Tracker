package com.niketh.tasks.controller;

import com.fasterxml.jackson.annotation.OptBoolean;
import com.niketh.tasks.domain.dto.TaskDto;
import com.niketh.tasks.domain.entities.Task;
import com.niketh.tasks.mappers.TaskMapper;
import com.niketh.tasks.services.TaskService;
import com.niketh.tasks.services.impl.TaskServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/task-lists/{tasks_list_id}/tasks")
public class TasksController {

    private  final TaskServiceImpl taskService;
    private final TaskMapper taskMapper;

    public TasksController(TaskServiceImpl taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("tasks_list_id") UUID taskListId) {
        return taskService.listTask(taskListId).stream().map(taskMapper::toDto).toList();
    }

    @PostMapping
    public TaskDto createTask(@PathVariable("tasks_list_id") UUID taskListId,
                              @RequestBody TaskDto taskDto) {
        Task createdTask = taskService.createTask(taskListId, taskMapper.fromDto(taskDto));
        return taskMapper.toDto(createdTask);
    }

    @GetMapping(path = "/{task_id}")
    public Optional<TaskDto> getTask(@PathVariable("tasks_list_id") UUID taskListId,
                                     @PathVariable("task_id") UUID taskId) {
        return taskService.getTask(taskListId, taskId).map(taskMapper::toDto);
    }

    @PutMapping(path = "/{task_id}")
    public TaskDto updateTask(@PathVariable("tasks_list_id") UUID taskListId,
                              @PathVariable("task_id") UUID taskId,
                              @RequestBody TaskDto taskDto) {
        Task updatedTask = taskService.updateTask(taskListId, taskId, taskMapper.fromDto(taskDto));
        return taskMapper.toDto(updatedTask);
    }

    @DeleteMapping(path = "/{task_id}")
    public void deleteTask(@PathVariable("tasks_list_id") UUID taskListId,
                           @PathVariable("task_id") UUID taskId) {
        taskService.deleteTask(taskListId, taskId);
    }
}
