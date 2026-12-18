package PrintJobManagment;

public class PrintJobQueueManagement {

    public static void main(String[] args) {

        CircularArrayQueue printQueue =
                new CircularArrayQueue();

        System.out.println("==========================================");
        System.out.println("       PRINT JOB QUEUE MANAGEMENT");
        System.out.println("==========================================");

        // STEP 1: CHECK NEW QUEUE

        System.out.println("\nSTEP 1: CHECK NEW QUEUE");

        System.out.println("Queue Size: " + printQueue.size());
        System.out.println("Is Empty: " + printQueue.isEmpty());
        System.out.println("Capacity: " + printQueue.getCapacity());

        printQueue.dequeue();


        // STEP 2: CREATE OBJECTS AND ENQUEUE J101-J104

        System.out.println("\nSTEP 2: ADD FOUR PRINT JOBS");

        PrintJob job1 = new PrintJob(
                "J101", "Muno", "Assignment1.pdf", 5);

        PrintJob job2 = new PrintJob(
                "J102", "Ahmed", "Computer.docx", 3);

        PrintJob job3 = new PrintJob(
                "J103", "Bile", "DataStructure.pdf", 4);

        PrintJob job4 = new PrintJob(
                "J104", "Maymuun", "JavaProject.docx", 6);

        printQueue.enqueue(job1);
        printQueue.enqueue(job2);
        printQueue.enqueue(job3);
        printQueue.enqueue(job4);

        System.out.println("\nQueue Size: " + printQueue.size());
        System.out.println("Is Full: " + printQueue.isFull());
        System.out.println("Capacity: " + printQueue.getCapacity());


        // STEP 3: DEQUEUE TWICE

        System.out.println("\nSTEP 3: PROCESS TWO PRINT JOBS");

        printQueue.dequeue();
        printQueue.dequeue();

        System.out.println("\nCurrent Queue Size: "
                + printQueue.size());


        // STEP 4: ADD J105 AND J106

        System.out.println("\nSTEP 4: ADD TWO MORE PRINT JOBS");

        PrintJob job5 = new PrintJob(
                "J105", "Aisha", "Database.pdf", 2);

        PrintJob job6 = new PrintJob(
                "J106", "Maxamuud", "Networking.docx", 7);

        printQueue.enqueue(job5);
        printQueue.enqueue(job6);

        System.out.println("\nQueue Size: " + printQueue.size());

        // Display circular array wrap-around
        printQueue.displayPhysicalStorage();


        // STEP 5: ADD J107

        System.out.println("\nSTEP 5: ADD J107");

        PrintJob job7 = new PrintJob(
                "J107", "Sakariye", "Programming.pdf", 8);

        printQueue.enqueue(job7);

        System.out.println("\nQueue Size: " + printQueue.size());
        System.out.println("Capacity: " + printQueue.getCapacity());

        printQueue.displayAll();


        // STEP 6: DISPLAY AND PROCESS ALL JOBS

        System.out.println("\nSTEP 6: PROCESS ALL WAITING JOBS");

        printQueue.displayAll();

        System.out.println("\nPROCESSING PRINT JOBS:");

        while (!printQueue.isEmpty()) {

            printQueue.dequeue();
        }

        System.out.println("\nFinal Queue Size: "
                + printQueue.size());

        System.out.println("Is Empty: "
                + printQueue.isEmpty());


        // STEP 7: TEST EXPANSION SEPARATELY

        System.out.println("\nSTEP 7: TEST CAPACITY EXPANSION");

        CircularArrayQueue expansionTest =
                new CircularArrayQueue();

        PrintJob testJob1 = new PrintJob(
                "J201", "Hafsa", "Test1.pdf", 2);

        PrintJob testJob2 = new PrintJob(
                "J202", "Naima", "Test2.docx", 4);

        expansionTest.enqueue(testJob1);
        expansionTest.enqueue(testJob2);

        System.out.println("\nBEFORE EXPANSION");

        expansionTest.displayAll();

        expansionTest.expandCapacity();

        System.out.println("\nAFTER EXPANSION");

        expansionTest.displayAll();

        System.out.println("\nSize: " + expansionTest.size());

        System.out.println("Capacity: "
                + expansionTest.getCapacity());


        // FINAL RESULT

        System.out.println("\n==========================================");
        System.out.println("          TESTING COMPLETED");
        System.out.println("==========================================");
    }
}