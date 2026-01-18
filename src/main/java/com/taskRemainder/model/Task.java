package com.taskRemainder.model;

import com.taskRemainder.enums.RecurrenceType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.*;
import java.util.Set;

@Entity
@Table(name="tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String description;
    @Enumerated(EnumType.STRING)
    private RecurrenceType recurrenceType=RecurrenceType.WEEKLY;
    @ElementCollection
    @CollectionTable(
            name = "task_specific_dates",
            joinColumns = @JoinColumn(name = "task_id")
    )
    private Set<LocalDate> specificDates;
    @ElementCollection
    @CollectionTable(
            name = "task_weekly_days",
            joinColumns = @JoinColumn(name = "task_id")
    )
    @Enumerated(EnumType.STRING)
    private Set<DayOfWeek> weeklyDays;
    @ElementCollection
    @CollectionTable(
            name = "task_monthly_dates",
            joinColumns = @JoinColumn(name = "task_id")
    )
    private Set<Integer> monthlyDates;
    @ElementCollection
    @CollectionTable(
            name = "task_yearly_dates",
            joinColumns = @JoinColumn(name = "task_id")
    )
    private Set<MonthDay> yearlyDates;
    private LocalTime executionTime;
    private boolean isActive=true;
    private boolean isDeleted=false;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at",nullable = false)
    private LocalDateTime updatedAt;

    public Task() {
    }

    public Task(long id, String name, String description, boolean isActive, boolean isDeleted, User user) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.isActive = isActive;
        this.isDeleted = isDeleted;
        this.user = user;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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
