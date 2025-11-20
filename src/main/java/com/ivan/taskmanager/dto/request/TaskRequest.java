package com.ivan.taskmanager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * DTO para solicitud de creación/actualización de tareas.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public class TaskRequest {
    
    @NotBlank(message = "Task title is required")
    @Size(min = 1, max = 200, message = "Task title must not exceed 200 characters")
    private String title;
    
    @Size(max = 2000, message = "Task description must not exceed 2000 characters")
    private String description;
    
    private LocalDateTime dueDate;
    
    private Boolean completed = false;
    
    public TaskRequest() {}
    
    public TaskRequest(String title, String description, LocalDateTime dueDate, Boolean completed) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = completed != null ? completed : false;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    
    public Boolean getCompleted() {
        return completed;
    }
    
    public void setCompleted(Boolean completed) {
        this.completed = completed != null ? completed : false;
    }
}
