package practice;

public class Job {

    private String jobId;
    private String studentName;
    private String documentName;
    private int pages;

    public Job(String jobId, String studentName,
               String documentName, int pages) {

        this.jobId = jobId;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void displayJob() {
        System.out.println("Job ID: " + jobId);
        System.out.println("Student: " + studentName);
        System.out.println("Document: " + documentName);
        System.out.println("Pages: " + pages);
        System.out.println("----------------------");
    }

    @Override
    public String toString() {
        return "Job ID: " + jobId +
                ", Student: " + studentName +
                ", Document: " + documentName +
                ", Pages: " + pages;
    }
}