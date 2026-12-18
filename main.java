package practice;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        circularQueueArray<Job> queue =
                new circularQueueArray<>();

        int choice;

        do {

            System.out.println("\n===== PRINT JOB QUEUE =====");
            System.out.println("1. Add 8 Jobs");
            System.out.println("2. Dequeue Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Queue Size");
            System.out.println("5. Check Empty");
            System.out.println("6. Check Full");
            System.out.println("7. Display Capacity");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    for (int i = 1; i <= 8; i++) {

                        System.out.println("\n===== JOB " + i + " =====");

                        System.out.print("Job ID: ");
                        String jobId = input.nextLine();

                        System.out.print("Student Name: ");
                        String name = input.nextLine();

                        System.out.print("Document Name: ");
                        String document = input.nextLine();

                        System.out.print("Number of Pages: ");
                        int pages = input.nextInt();
                        input.nextLine();

                        Job job = new Job(
                                jobId, name, document, pages
                        );

                        queue.enqueue(job);

                        System.out.println("Job added successfully!");
                    }

                    System.out.println("\nAll 8 Jobs added!");
                    break;

                case 2:

                    Job removed = queue.dequeue();

                    if (removed != null) {
                        System.out.println("\nJob processed successfully!");
                        removed.displayJob();
                    } else {
                        System.out.println("Queue is empty!");
                    }

                    break;

                case 3:

                    queue.displayAll();
                    break;

                case 4:

                    System.out.println("Queue Size: " + queue.Size());
                    break;

                case 5:

                    System.out.println("Is Empty: " + queue.isEmpty());
                    break;

                case 6:

                    System.out.println("Is Full: " + queue.isFull());
                    break;

                case 7:

                    System.out.println("Capacity: " + queue.getCapacity());
                    break;

                case 0:

                    System.out.println("Program closed!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }
}