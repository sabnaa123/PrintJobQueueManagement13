public class Main {

    public static void main(String[] args) {

        PrintQueue printQueue = new PrintQueue();

        // Adding sample print jobs
        printQueue.addJob(new PrintJob("Assignment.pdf", 10));
        printQueue.addJob(new PrintJob("Report.docx", 15));
        printQueue.addJob(new PrintJob("Notes.pdf", 5));

        // Display all jobs
        printQueue.viewJobs();

        // Display queue size
        printQueue.displayQueue();

        // Process next job
        printQueue.processNextJob();

        // View remaining jobs
        printQueue.viewJobs();

        // Remove a job
        printQueue.removeJob("Notes.pdf");

        // Display final queue
        printQueue.viewJobs();

        printQueue.displayQueue();
    }
}