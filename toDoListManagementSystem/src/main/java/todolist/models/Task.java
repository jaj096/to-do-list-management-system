package todolist.models;

import todolist.enums.*;
import todolist.interfaces.Displayable;

public abstract class Task implements Displayable {

    private String title;
    private Priority priority;
    private Status status;

    // Default constructor
    public Task() {
        this.title = "Untitled";
        this.priority = Priority.LOW;
        this.status = Status.PENDING;
    }

    // Parameterized constructor
    public Task(String title, Priority priority) {
        this.title = title;
        this.priority = priority;
        this.status = Status.PENDING;
    }

    // Encapsulation
    public String getTitle() {
        return title;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public void markDone() {
        status = Status.DONE;
    }

    // Abstract method
    public abstract void taskType();

    // Object method
    @Override
    public void displayInfo() {
        System.out.println(title + " | " + priority + " | " + status);
    }
}

