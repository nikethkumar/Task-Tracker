package com.niketh.tasks.mappers;

import com.niketh.tasks.domain.dto.TaskDto;
import com.niketh.tasks.domain.dto.TaskListDto;
import com.niketh.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
