package com.taskRemainder.repository;

import com.taskRemainder.dto.TaskExecutionResponseDto;
import com.taskRemainder.model.Task;
import com.taskRemainder.projection.TodayTaskProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {

    @Query(value = """
SELECT DISTINCT
    t.id  AS taskId,
    t.name as name,
    t.description as dscription,
    t.execution_time as executionTime,
    CASE WHEN te.remainder_sent = 1 THEN true ELSE false END AS reminderSent,
    CASE WHEN te.is_completed = 1 THEN true ELSE false END AS completed,
    te.completed_at AS completedDate
FROM tasks t
LEFT JOIN task_specific_dates sd 
       ON t.id = sd.task_id AND sd.specific_dates = :today
LEFT JOIN task_weekly_days wd 
       ON t.id = wd.task_id AND wd.weekly_days = :dayOfWeek
LEFT JOIN task_monthly_dates md 
       ON t.id = md.task_id AND md.monthly_dates = :dayOfMonth
LEFT JOIN task_yearly_dates yd 
       ON t.id = yd.task_id AND yd.yearly_dates = :monthDay
LEFT JOIN task_execution te
       ON te.task_id = t.id AND te.execution_date = :today
WHERE t.user_id = :userId
  AND t.is_active = true
  AND t.is_deleted = false
  AND (
        sd.specific_dates IS NOT NULL
     OR wd.weekly_days IS NOT NULL
     OR md.monthly_dates IS NOT NULL
     OR yd.yearly_dates IS NOT NULL
  )
""", nativeQuery = true)
    List<TodayTaskProjection> findTodayTasksOfUser(
            @Param("today") LocalDate today,
            @Param("dayOfWeek") String dayOfWeek,
            @Param("dayOfMonth") int dayOfMonth,
            @Param("monthDay") String monthDay,
            @Param("userId") Long userId
    );


    @Query(value = """
SELECT DISTINCT
    t.id  AS taskId,
    t.user_id AS userId,
    t.name AS name,
    t.description AS description,
    t.execution_time AS executionTime,

    CASE WHEN te.remainder_sent = 1 THEN true ELSE false END AS reminderSent,
    CASE WHEN te.is_completed = 1 THEN true ELSE false END AS completed,
    te.completed_at AS completedDate

FROM tasks t

LEFT JOIN task_specific_dates sd 
       ON t.id = sd.task_id AND sd.specific_dates = :today

LEFT JOIN task_weekly_days wd 
       ON t.id = wd.task_id AND wd.weekly_days = :dayOfWeek

LEFT JOIN task_monthly_dates md 
       ON t.id = md.task_id AND md.monthly_dates = :dayOfMonth

LEFT JOIN task_yearly_dates yd 
       ON t.id = yd.task_id AND yd.yearly_dates = :monthDay

LEFT JOIN task_execution te
       ON te.task_id = t.id AND te.execution_date = :today

WHERE t.is_active = true
  AND t.is_deleted = false

  AND t.execution_time BETWEEN :now AND :next10Min

  AND (te.remainder_sent = 0 OR te.remainder_sent IS NULL)

  AND (
        sd.specific_dates IS NOT NULL
     OR wd.weekly_days IS NOT NULL
     OR md.monthly_dates IS NOT NULL
     OR yd.yearly_dates IS NOT NULL
  )
""", nativeQuery = true)
    List<TodayTaskProjection> findTasksForReminder(
            @Param("today") LocalDate today,
            @Param("dayOfWeek") String dayOfWeek,
            @Param("dayOfMonth") int dayOfMonth,
            @Param("monthDay") String monthDay,
            @Param("now") LocalTime now,
            @Param("next10Min") LocalTime next10Min
    );


}
