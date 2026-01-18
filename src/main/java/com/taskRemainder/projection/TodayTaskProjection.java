package com.taskRemainder.projection;

import java.time.LocalDateTime;
import java.time.LocalTime;

public interface TodayTaskProjection {

    Long getTaskId();

    long getUserId();

    String getName();

    String getDescription();

    LocalTime getExecutionTime();

    Integer getCompleted();

    Integer getReminderSent();

    LocalDateTime getCompletedDate();
}

