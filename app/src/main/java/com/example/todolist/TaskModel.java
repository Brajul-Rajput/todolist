package com.example.todolist;

public class TaskModel {
    private String task;

    public TaskModel(String task) {
        this.task = task;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
}
it