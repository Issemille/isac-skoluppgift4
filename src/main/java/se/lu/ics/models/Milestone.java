package se.lu.ics.models;

import java.sql.Date;

public class Milestone {
    private String milestoneName;
    private Date milestoneDate;
    private String milestoneDescription;
    private int milestoneId;
    private Project project;

    // Constructor
    public Milestone(String milestoneName, Date milestoneDate, String milestoneDescription, Project project, int milestoneId) {
        this.milestoneName = milestoneName;
        this.milestoneDate = milestoneDate;
        this.milestoneDescription = milestoneDescription;
        this.project = project;
        this.milestoneId = milestoneId;
    }

    public Milestone() {
    }

    // Getters and Setters
    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public Date getMilestoneDate() {
        return milestoneDate;
    }

    public void setMilestoneDate(Date milestoneDate) {
        this.milestoneDate = milestoneDate;
    }

    public String getMilestoneDescription() {
        return milestoneDescription;
    }

    public void setMilestoneDescription(String milestoneDescription) {
        this.milestoneDescription = milestoneDescription;
    }

    public int getMilestoneId() {
        return milestoneId;
    }

    public void setMilestoneId(int milestoneId) {
        this.milestoneId = milestoneId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

}
