package com.taskRemainder.service;

import com.taskRemainder.dto.TaskCreationDto;
import com.taskRemainder.dto.TaskExecutionResponseDto;
import com.taskRemainder.dto.TaskResponseDto;
import com.taskRemainder.dto.TaskViewDto;
import com.taskRemainder.exception.UserNotFoundException;
import com.taskRemainder.model.Task;
import com.taskRemainder.model.User;
import com.taskRemainder.projection.TodayTaskProjection;
import com.taskRemainder.repository.TaskRepository;
import com.taskRemainder.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private TaskRepository taskRepository;
    private UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,UserRepository userRepository)
    {
        this.taskRepository=taskRepository;
        this.userRepository=userRepository;
    }

    public TaskResponseDto addTask(TaskCreationDto taskCreationDto)
    {
        User user=userRepository.findById(taskCreationDto.getUserId()).orElseThrow(
                ()->new UserNotFoundException("user not found with id "+taskCreationDto.getUserId()));

        Task task=new Task();
        task.setName(taskCreationDto.getName());
        task.setDescription(taskCreationDto.getDescription());
        task.setUser(user);
        task.setRecurrenceType(taskCreationDto.getRecurrenceType());
        task.setExecutionTime(taskCreationDto.getExecutionTime());
        validateRecurrence(taskCreationDto,task);
        Task addedTask= taskRepository.save(task);


        TaskResponseDto response=new TaskResponseDto(addedTask.getId(),addedTask.getName(),addedTask.getDescription(),addedTask.getUser().getId(),addedTask.getRecurrenceType(),addedTask.isActive(),addedTask.isDeleted(),addedTask.getCreatedAt(),addedTask.getUpdatedAt());
        response.setExecutionTime(addedTask.getExecutionTime());

        return response;
    }

    public Map<Long,TaskViewDto> getTodayTasks(long userId)
    {
        LocalDate today = LocalDate.now();

        List<TodayTaskProjection> todayTasks=taskRepository.findTodayTasksOfUser(
                today,
                today.getDayOfWeek().name(),
                today.getDayOfMonth(),
                today.format(DateTimeFormatter.ofPattern("--MM-dd")),
                userId
        );

        Map<Long, TaskViewDto> response =
                todayTasks.stream()
                        .collect(Collectors.toMap(
                                TodayTaskProjection::getTaskId,
                                dto -> {
                                    TaskViewDto view = new TaskViewDto();
                                    view.setName(dto.getName());
                                    view.setExecutionTime(dto.getExecutionTime());
                                    view.setCompleted(dto.getCompleted() == 1);
                                    view.setReminderSent(dto.getReminderSent() == 1);
                                    view.setCompletedDate(dto.getCompletedDate());
                                    return view;
                                }
                        ));


        return response;

    }

    private void validateRecurrence(TaskCreationDto dto,Task task) {

        switch (dto.getRecurrenceType()) {

            case SPECIFIC_DATES -> {
                if (dto.getSpecificDates() == null || dto.getSpecificDates().isEmpty())
                    throw new IllegalArgumentException("Specific dates are required");
                task.setSpecificDates(dto.getSpecificDates());
            }

            case WEEKLY -> {
                if (dto.getWeeklyDays() == null || dto.getWeeklyDays().isEmpty())
                    throw new IllegalArgumentException("Weekly days are required");
                task.setWeeklyDays(dto.getWeeklyDays());
            }

            case MONTHLY -> {
                if (dto.getMonthlyDates() == null || dto.getMonthlyDates().isEmpty())
                    throw new IllegalArgumentException("Monthly dates are required");

                for (Integer d : dto.getMonthlyDates()) {
                    if (d < 1 || d > 31)
                        throw new IllegalArgumentException("Invalid monthly date: " + d);
                }
                task.setMonthlyDates(dto.getMonthlyDates());
            }

            case YEARLY -> {
                if (dto.getYearlyDates() == null || dto.getYearlyDates().isEmpty())
                    throw new IllegalArgumentException("Yearly months are required");
                task.setYearlyDates(dto.getYearlyDates());
            }
        }
    }


}
