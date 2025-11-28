package se.lu.ics.models;
import java.sql.Date;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Project {
// - projectId,projectName, startDate, expDuration, budget, list <consultant>
private int projectId;
private String projectName;
private Date startDate;
private int expDuration;
private int projectBudget;
private ObservableList<Consultant> consultants;

// Constructor
public Project(int projectId, String projectName, Date startDate, int expDuration, int projectBudget, ObservableList<Consultant> consultants) {
this.projectId = projectId;
this.projectName = projectName;
this.startDate = startDate;
this.expDuration = expDuration;
this.projectBudget = projectBudget;
this.consultants = consultants != null ? consultants : FXCollections.observableArrayList();
}

public Project() {  
}

// Getters and Setters
public int getProjectId() {
return projectId;
}

public String getProjectName() {
return projectName;
}

public Date getStartDate() {
return startDate;
}

public int getExpDuration() {
return expDuration;
}

public int getProjectBudget() {
return projectBudget;
}

public ObservableList<Consultant> getConsultants() {
return consultants;
}

public void setConsultants(ObservableList<Consultant> consultants) {
this.consultants = consultants;
}

public void setProjectId(int projectId) {
this.projectId = projectId;
}

public void setProjectName(String projectName) {
this.projectName = projectName;
}

public void setStartDate(Date startDate) {
this.startDate = startDate;
}

public void setExpDuration(int expDuration) {
this.expDuration = expDuration;
}

public void setProjectBudget(int projectBudget) {
this.projectBudget = projectBudget;
}
}

