package com.example.todolist;

import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Task implements Serializable {
    private long id;
    private String title;
    private Date deadline;
    private String description;

    public Task(String title, Date deadline, String description) {
        this.title = title;
        this.deadline = deadline;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuration() {
        // Calculate days between now and deadline
        long diffInMillies = deadline.getTime() - new Date().getTime();
        return (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }
}