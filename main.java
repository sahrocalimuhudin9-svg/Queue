package practice;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        circularQueueArray<Job> queue =
                new circularQueueArray<>();

        // Store 8 Jobs
        Job[] jobs = {

                new Job("J001", "Ahmed", "Report.pdf", 10),
                new Job("J002", "Ali", "Assignment.docx", 5),
                new Job("J003", "Hassan", "Project.pdf", 15),
                new Job("J004", "Amina", "Research.pdf", 20),
                new Job("J005", "Fatima", "Notes.docx", 8),
                new Job("J006", "Omar", "Book.pdf", 30),
                new Job("J007", "Maryan", "Lab.pdf", 12),
                new Job("J008", "Abdi", "Document.pdf", 6)
        };

        // Enqueue all Jobs
        for (Job job : jobs) {
            queue.enqueue(job);
        }

        System.out.println("8 Jobs added successfully!");

        int choice;

        do {

            System.out.println("\n===== PRINT JOB QUEUE =====");
            System.out.println("1. Display All Jobs");
            System.out.println("2. Dequeue Job");
            System.out.println("3. Queue Size");
            System.out.println("4. Check Empty");
            System.out.println("5. Check Full");
            System.out.println("6. Display Capacity");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");


            Scanner input=new Scanner(System.in);
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    queue.displayAll();
                    break;

                case 2:

                    Job removed = queue.dequeue();

                    if (removed != null) {
                        System.out.println("\nJob Processed:");
                        removed.displayJob();
                    }

                    break;

                case 3:
                    System.out.println("Queue Size: " + queue.Size());
                    break;

                case 4:
                    System.out.println("Is Empty: " + queue.isEmpty());
                    break;

                case 5:
                    System.out.println("Is Full: " + queue.isFull());
                    break;

                case 6:
                    System.out.println("Capacity: " + queue.getCapacity());
                    break;

                case 0:
                    System.out.println("Program closed!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}