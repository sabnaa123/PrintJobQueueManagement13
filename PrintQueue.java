import java.util.LinkedList;
import java.util.Queue;

public class PrintQueue {

    private Queue<PrintJob> queue = new LinkedList<>();

    public void addJob(PrintJob job) {
        queue.add(job);
        System.out.println("Print job added successfully!");
    }

    public void viewJobs() {
        if (queue.isEmpty()) {
            System.out.println("No print jobs available.");
            return;
        }

        System.out.println("\n--- Print Job Queue ---");

        for (PrintJob job : queue) {
            job.displayJob();
        }
    }

    public void processNextJob() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        PrintJob job = queue.poll();

        System.out.println("Processing print job:");
        job.displayJob();
        System.out.println("Print job completed!");
    }

    public void removeJob(String jobName) {
        boolean removed = queue.removeIf(
                job -> job.getJobName().equalsIgnoreCase(jobName)
        );

        if (removed) {
            System.out.println("Job removed successfully!");
        } else {
            System.out.println("Job not found!");
        }
    }

    public void displayQueue() {
        System.out.println("Total jobs waiting: " + queue.size());
    }
}
