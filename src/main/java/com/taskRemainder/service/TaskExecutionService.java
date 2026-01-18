package com.taskRemainder.service;

import com.taskRemainder.dto.TaskExecuteRequest;
import com.taskRemainder.dto.TaskExecutionResponseDto;
import com.taskRemainder.model.Task;
import com.taskRemainder.model.TaskExecution;
import com.taskRemainder.repository.TaskExecutionRepository;
import com.taskRemainder.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TaskExecutionService {

    private TaskExecutionRepository taskExecutionRepository;
    private TaskRepository taskRepository;

    public TaskExecutionService(TaskExecutionRepository taskExecutionRepository,TaskRepository taskRepository)
    {
        this.taskExecutionRepository=taskExecutionRepository;
        this.taskRepository=taskRepository;
    }

    public TaskExecutionResponseDto updateTask(TaskExecuteRequest taskExecuteRequest)
    {
        Task task=taskRepository.findById(taskExecuteRequest.getTaskId()).orElseThrow(()-> new RuntimeException("Task not found with id "+taskExecuteRequest.getTaskId()));
        LocalDate date=LocalDate.now();
        Optional<TaskExecution> optional=taskExecutionRepository.findByTaskIdAndExecutionDate(taskExecuteRequest.getTaskId(), date);
        TaskExecution taskExecution=optional.orElseGet(()->
        {
            TaskExecution taskexe = new TaskExecution();
            taskexe.setTask(task);
            taskexe.setExecutionDate(date);
            return taskexe;
        });

        taskExecution.setCompleted(taskExecuteRequest.isCompleted());
        if(taskExecuteRequest.isCompleted()) {
            taskExecution.setCompletedAt(LocalDateTime.now());
        }
        else
        {
            taskExecution.setCompletedAt(null);
        }

        taskExecutionRepository.save(taskExecution);

        TaskExecutionResponseDto response=new TaskExecutionResponseDto(taskExecution.getTask().getId(), taskExecution.isCompleted(),taskExecution.getCompletedAt(),taskExecution.getExecutionDate());
        return response;

    }

}
