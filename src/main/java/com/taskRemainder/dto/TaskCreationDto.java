package com.taskRemainder.dto;

import com.taskRemainder.enums.RecurrenceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.MonthDay;
import java.util.Set;

public class TaskCreationDto {

    @NotBlank(message = "task name must be there")
    private String name;
    private String description;
    @NotNull
    private long userId;
    private RecurrenceType recurrenceType;
    private Set<LocalDate> specificDates;
    private Set<DayOfWeek> weeklyDays;
    private Set<Integer> monthlyDates;
    private Set<MonthDay> yearlyDates;
    @NotNull
    private LocalTime executionTime;


    public TaskCreationDto() {
    }

    public TaskCreationDto(String name, String description, long userId,RecurrenceType recurrenceType) {
        this.name = name;
        this.description = description;
        this.userId = userId;
        this.recurrenceType=recurrenceType;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RecurrenceType getRecurrenceType() {
        return recurrenceType;
    }

    public void setRecurrenceType(RecurrenceType recurrenceType) {
        this.recurrenceType = recurrenceType;
    }

    public Set<LocalDate> getSpecificDates() {
        return specificDates;
    }

    public void setSpecificDates(Set<LocalDate> specificDates) {
        this.specificDates = specificDates;
    }

    public Set<DayOfWeek> getWeeklyDays() {
        return weeklyDays;
    }

    public void setWeeklyDays(Set<DayOfWeek> weeklyDays) {
        this.weeklyDays = weeklyDays;
    }

    public Set<Integer> getMonthlyDates() {
        return monthlyDates;
    }

    public void setMonthlyDates(Set<Integer> monthlyDates) {
        this.monthlyDates = monthlyDates;
    }

    public Set<MonthDay> getYearlyDates() {
        return yearlyDates;
    }

    public void setYearlyDates(Set<MonthDay> yearlyDates) {
        this.yearlyDates = yearlyDates;
    }

    public LocalTime getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(LocalTime executionTime) {
        this.executionTime = executionTime;
    }
}
