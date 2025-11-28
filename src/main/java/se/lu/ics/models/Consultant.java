package se.lu.ics.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Consultant {
    private String firstName;
    private String lastName;
    private int employeeId;
    private String title;
    private String division;
    private ObservableList<Project> projects;

    // Constructor
    public Consultant(String firstName, String lastName, int employeeId, String title, String division, ObservableList<Project> projects) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeId = employeeId;
        this.title = title;
        this.division = division;
        this.projects = projects != null ? projects : FXCollections.observableArrayList();
    }

    public Consultant() {
    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getTitle() {
        return title;
    }

    public String getDivision() {
        return division;
    }

    public ObservableList<Project> getProjects() {
        return projects;
    }

    public void setProjects(ObservableList<Project> projects) {
        this.projects = projects;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    
}
