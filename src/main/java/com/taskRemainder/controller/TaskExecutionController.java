package com.taskRemainder.controller;

import com.taskRemainder.dto.TaskExecuteRequest;
import com.taskRemainder.dto.TaskExecutionResponseDto;
import com.taskRemainder.dto.TaskResponseDto;
import com.taskRemainder.service.TaskExecutionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/task/execute")
public class TaskExecutionController {

    private TaskExecutionService taskExecutionService;

    public  TaskExecutionController(TaskExecutionService taskExecutionService)
    {
        this.taskExecutionService=taskExecutionService;
    }

    @PostMapping("/update")
    public ResponseEntity<TaskExecutionResponseDto> updateTask(@Valid @RequestBody TaskExecuteRequest taskExecuteRequest)
    {
        TaskExecutionResponseDto response=taskExecutionService.updateTask(taskExecuteRequest);
        return ResponseEntity.ok().body(response);
    }
}
