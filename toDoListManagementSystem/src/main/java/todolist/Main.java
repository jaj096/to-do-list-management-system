package todolist;

import todolist.models.*;
import todolist.enums.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        tasks.add(new TimedTask("Finish Java project", Priority.HIGH, 1));
        tasks.add(new TimedTask("Buy groceries", Priority.MEDIUM, 3));

        int choice;

        while (true) {

            showMenu();
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 4) break; // break requirement

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> markTaskDone();
            }
        }

        showBoard();
    }

    // Method with parameters
    static void addTask() {
        System.out.print("Task title: ");
        String title = sc.nextLine();

        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
        Priority p = Priority.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Due days: ");
        int days = sc.nextInt();
        sc.nextLine();

        tasks.add(new TimedTask(title, p, days));
    }

    // FOR-EACH loop
    static void viewTasks() {
        for (Task t : tasks) {
            t.displayInfo();
        }
    }

    // FOR loop
    static void markTaskDone() {
        System.out.print("Enter index: ");
        int index = sc.nextInt();

        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markDone();
        }
    }

    static void showMenu() {
        System.out.println("\n1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task Done");
        System.out.println("4. Exit");
    }

    // 2D array + nested loops
    static void showBoard() {
        String[][] board = {
            {"HIGH", "MEDIUM", "LOW"},
            {"TODO", "DOING", "DONE"}
        };

        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + "\t");
            }
            System.out.println();
        }
    }
}


