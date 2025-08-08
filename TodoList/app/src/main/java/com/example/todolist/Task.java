package com.example.todolist;

import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Task implements Serializable {
    private String title;
    private Date deadline;
    private String description;

    public Task(String title, Date deadline, String description) {
        this.title = title;
        this.deadline = deadline;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public Date getDeadline() {
        return deadline;
    }

    public String getDescription() {
        return description;
    }

    public int getDaysLeft() {
        // Calculate days between now and deadline
        long diffInMillies = deadline.getTime() - new Date().getTime();
        return (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }
}