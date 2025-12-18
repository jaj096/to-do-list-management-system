package todolist.models;

import todolist.enums.Priority;

public class TimedTask extends Task {

    private int dueDays;

    public TimedTask() {
        super();
        this.dueDays = 0;
    }

    public TimedTask(String title, Priority priority, int dueDays) {
        super(title, priority); // super()
        this.dueDays = dueDays;
    }

    // Method overriding
    @Override
    public void taskType() {
        System.out.println("Timed Task (Due in " + dueDays + " days)");
    }

    // Polymorphism
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Due in: " + dueDays + " days");
    }
}

