package com.taskRemainder.service;

import com.taskRemainder.dto.TaskResponseDto;
import com.taskRemainder.projection.TodayTaskProjection;
import com.taskRemainder.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class CronService {


    private TaskRepository taskRepository;

    public CronService(TaskRepository taskRepository)
    {
        this.taskRepository=taskRepository;
    }


    public List<TodayTaskProjection> getTasksForReminder()
    {
        LocalTime localTime=LocalTime.now();
        LocalTime next10MIn=LocalTime.now().plusMinutes(10);
        LocalDate today = LocalDate.now();

        List<TodayTaskProjection> todayTasks=taskRepository.findTasksForReminder(
                today,
                today.getDayOfWeek().name(),
                today.getDayOfMonth(),
                today.format(DateTimeFormatter.ofPattern("--MM-dd")),
                localTime,
                next10MIn);

        return  todayTasks;
    }
}
