package PrintJobManagment;



public class PrintJob {

    private String jobId;
    private String studentName;
    private String documentName;
    private int pages;

    public PrintJob(String jobId, String studentName,
                    String documentName, int pages) {

        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getJobId() {
        return jobId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

    public void displayJob() {

        System.out.printf("%-10s %-18s %-22s %-6d%n",
                jobId, studentName, documentName, pages);
    }
}