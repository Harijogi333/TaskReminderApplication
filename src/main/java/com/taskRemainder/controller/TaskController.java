package com.taskRemainder.controller;

import com.taskRemainder.dto.*;
import com.taskRemainder.projection.TodayTaskProjection;
import com.taskRemainder.service.CronService;
import com.taskRemainder.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/task")
public class TaskController {

    private TaskService taskService;
    private CronService cronService;

    public TaskController(TaskService taskService,CronService cronService)

    {
        this.taskService=taskService;
        this.cronService=cronService;
    }

    @PostMapping("/add")
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskCreationDto taskCreationDto)
    {
        TaskResponseDto response=taskService.addTask(taskCreationDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @GetMapping("/get/today/tasks/{userId}")
    public ResponseEntity<Map<Long,TaskViewDto>> getTodayTasks(@PathVariable long userId)
    {
        Map<Long, TaskViewDto> todayTasksList=taskService.getTodayTasks(userId);
        return ResponseEntity.ok().body(todayTasksList);
    }

    @GetMapping("/get/tasks/remind")
    public ResponseEntity<List<TodayTaskProjection>> getTasksRemind()
    {
        List<TodayTaskProjection> taskReminds=cronService.getTasksForReminder();
        return ResponseEntity.ok().body(taskReminds);
    }

}
