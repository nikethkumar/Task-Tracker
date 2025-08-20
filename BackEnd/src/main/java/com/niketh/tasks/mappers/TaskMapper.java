package com.niketh.tasks.mappers;

import com.niketh.tasks.domain.dto.TaskDto;
import com.niketh.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
