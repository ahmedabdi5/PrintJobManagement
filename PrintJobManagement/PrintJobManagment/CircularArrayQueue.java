package PrintJobManagment;

public class CircularArrayQueue {

    private PrintJob[] queue;
    private int front;
    private int count;

    public CircularArrayQueue() {

        queue = new PrintJob[4];
        front = 0;
        count = 0;
    }

    // Check if queue is empty
    public boolean isEmpty() {

        return count == 0;
    }

    // Check if queue is full
    public boolean isFull() {

        return count == queue.length;
    }

    // Return queue size
    public int size() {

        return count;
    }

    // Return queue capacity
    public int getCapacity() {

        return queue.length;
    }

    // Get rear index
    public int getRearIndex() {

        if (isEmpty()) {
            return -1;
        }

        return (front + count - 1) % queue.length;
    }

    // Get next insertion index
    public int getNextInsertionIndex() {

        return (front + count) % queue.length;
    }

    // ENQUEUE
    public void enqueue(PrintJob newJob) {

        if (isFull()) {

            System.out.println("\nQueue is full!");

            expandCapacity();
        }

        int rear = getNextInsertionIndex();

        queue[rear] = newJob;

        count++;

        System.out.println("\nJob added successfully!");
        System.out.println("Job ID: " + newJob.getJobId());
        System.out.println("Student: " + newJob.getStudentName());
        System.out.println("Current Size: " + count);
        System.out.println("Capacity: " + queue.length);
    }

    // DEQUEUE
    public PrintJob dequeue() {

        if (isEmpty()) {

            System.out.println("\nQueue is empty!");

            return null;
        }

        PrintJob removedJob = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;

        count--;

        System.out.println("\nJob processed successfully!");
        System.out.println("Removed Job ID: "
                + removedJob.getJobId());

        return removedJob;
    }

    // VIEW NEXT JOB
    public void viewNextJob() {

        if (isEmpty()) {

            System.out.println("\nNo jobs waiting.");

        } else {

            System.out.println("\nNEXT PRINT JOB");

            displayHeader();

            queue[front].displayJob();
        }
    }

    // DISPLAY ALL JOBS
    public void displayAll() {

        if (isEmpty()) {

            System.out.println("\nQueue is empty.");

            return;
        }

        System.out.println("\nLOGICAL QUEUE ORDER");

        displayHeader();

        for (int i = 0; i < count; i++) {

            int index = (front + i) % queue.length;

            queue[index].displayJob();
        }

        System.out.println("-----------------------------------------------");
        System.out.println("Total Jobs: " + count);
    }

    // DISPLAY TABLE HEADER
    private void displayHeader() {

        System.out.printf("%-10s %-18s %-22s %-6s%n",
                "Job ID", "Student Name",
                "Document Name", "Pages");

        System.out.println(
                "---------------------------------------------------------------");
    }

    // EXPAND CAPACITY
    public void expandCapacity() {

        int oldCapacity = queue.length;

        int newCapacity = oldCapacity * 2;

        PrintJob[] newQueue = new PrintJob[newCapacity];

        for (int i = 0; i < count; i++) {

            int oldIndex = (front + i) % oldCapacity;

            newQueue[i] = queue[oldIndex];
        }

        queue = newQueue;

        front = 0;

        System.out.println("\nCAPACITY EXPANDED");
        System.out.println("Old Capacity: " + oldCapacity);
        System.out.println("New Capacity: " + newCapacity);
        System.out.println("Current Size: " + count);
        System.out.println("FIFO order preserved.");
    }

    // DISPLAY PHYSICAL ARRAY STORAGE
    public void displayPhysicalStorage() {

        System.out.println("\nPHYSICAL ARRAY STORAGE");

        System.out.println("Capacity: " + queue.length);
        System.out.println("Front Index: " + front);
        System.out.println("Rear Index: " + getRearIndex());
        System.out.println("Next Insertion Index: "
                + getNextInsertionIndex());

        System.out.println("\nArray Slots:");

        for (int i = 0; i < queue.length; i++) {

            System.out.print("Index " + i + ": ");

            if (queue[i] == null) {

                System.out.println("[ EMPTY ]");

            } else {

                System.out.println(
                        "[ " + queue[i].getJobId() + " ]");
            }
        }
    }

    // RESET QUEUE
    public void reset() {

        queue = new PrintJob[4];

        front = 0;

        count = 0;

        System.out.println("\nQueue reset successfully!");
        System.out.println("Size: 0");
        System.out.println("Capacity: 4");
    }
}