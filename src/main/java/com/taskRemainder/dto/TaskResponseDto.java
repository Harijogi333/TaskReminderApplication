package com.taskRemainder.dto;

import com.taskRemainder.enums.RecurrenceType;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.*;
import java.util.Set;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskResponseDto {

    private long id;
    private String name;
    private String description;
    private long userId;
    private RecurrenceType recurrenceType;
    private Set<LocalDate> specificDates;
    private Set<DayOfWeek> weeklyDays;
    private Set<Integer> monthlyDates;
    private Set<MonthDay> yearlyDates;
    private LocalTime executionTime;
    private boolean isActive;
    private boolean isDeleted;
    private LocalDateTime createdDt;
    private LocalDateTime updatedDt;

    public TaskResponseDto() {
    }

    public TaskResponseDto(long id, String name, String description, long userId,RecurrenceType recurrenceType,boolean isActive, boolean isDeleted, LocalDateTime createdDt, LocalDateTime updatedDt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.userId = userId;
        this.recurrenceType=recurrenceType;
        this.isActive = isActive;
        this.isDeleted = isDeleted;
        this.createdDt = createdDt;
        this.updatedDt = updatedDt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public LocalDateTime getCreatedDt() {
        return createdDt;
    }

    public void setCreatedDt(LocalDateTime createdDt) {
        this.createdDt = createdDt;
    }

    public LocalDateTime getUpdatedDt() {
        return updatedDt;
    }

    public void setUpdatedDt(LocalDateTime updatedDt) {
        this.updatedDt = updatedDt;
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
        this.yearlyDates= yearlyDates;
    }

    public LocalTime getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(LocalTime executionTime) {
        this.executionTime = executionTime;
    }
}
