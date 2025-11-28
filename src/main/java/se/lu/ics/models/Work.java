package se.lu.ics.models;

public class Work {
    private Consultant consultant;
    private Project project;
    private int hoursWorked;

    // Constructor
    public Work(Consultant consultant, Project project, int hoursWorked) {
        this.consultant = consultant;
        this.project = project;
        this.hoursWorked = hoursWorked;
    }

    public Work() {
    }

    // Getters and Setters
    public Consultant getConsultant() {
        return consultant;
    }

    public void setConsultant(Consultant consultant) {
        this.consultant = consultant;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }


    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

}

