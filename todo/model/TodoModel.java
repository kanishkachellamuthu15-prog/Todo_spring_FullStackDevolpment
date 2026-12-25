package com.example.todo.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "todo")
public class TodoModel implements Serializable { 

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column( nullable = false)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(nullable = false)
    private boolean completed = false;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
@PrePersist
    protected void createAt() {
        createAt = LocalDateTime.now();
        updateAt = createAt;
    }
    @PreUpdate
    protected void updateAt() {
        updateAt = LocalDateTime.now();
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public Boolean getCompleted() {
        return completed;
    }
    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
    public LocalDateTime getCreatedAt() {
        return createAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createAt = createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updateAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updateAt = updatedAt;
    }
}


