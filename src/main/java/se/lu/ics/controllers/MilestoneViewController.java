package se.lu.ics.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.time.LocalDate;
import se.lu.ics.data.DaoMilestone;
import se.lu.ics.data.DaoProject;
import se.lu.ics.models.Milestone;
import se.lu.ics.models.Project;
import se.lu.ics.util.AlertBox;

public class MilestoneViewController implements Initializable {

    private Project project;
    private Milestone milestone;
    private MainViewController parentController;
    private Stage stage;
    private DaoProject daoProject;
    

    private DaoMilestone daoMilestone;
    


    @FXML
    private DatePicker milestoneDatePicker;

    @FXML
    private TextArea milestoneDescriptionTextArea;

    @FXML
    private TextField milestoneNameTextField;

    @FXML
    private Button registerMilestoneButton;
    

    public MilestoneViewController() throws IOException {
        daoMilestone = new DaoMilestone();
        daoProject = new DaoProject();
    }




    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML 
    void registerMilestone() {
        if (!milestoneNameTextField.getText().isEmpty() && milestoneDatePicker.getValue() != null 
        && !milestoneDescriptionTextArea.getText().isEmpty()) {

            
            LocalDate localDate = LocalDate.of(2022, 1, 1);

            if (milestoneDatePicker.getValue().isAfter(localDate)) {
                Milestone milestone = new Milestone();
                milestone.setMilestoneName(milestoneNameTextField.getText());
                milestone.setMilestoneId(getDaoMilestone().getLatestMilestoneId() + 1);
                milestone.setMilestoneDate(java.sql.Date.valueOf(milestoneDatePicker.getValue()));
                milestone.setMilestoneDescription(milestoneDescriptionTextArea.getText());

                int projectNo = getDaoProject().getProjectNumber(getProject());
                getDaoMilestone().registerMilestoneToProject(milestone, getProject());

                getStage().close();
                getParentController().clearProjectTableViewSearch();
                getParentController().loadMilestones();


                getParentController().getOperationProjectLabel().setText("Added milestone " + milestone.getMilestoneId());
                getParentController().getOperationProjectLabel().setVisible(true);
            }

            else {
                AlertBox alertBox = new AlertBox(AlertType.ERROR, "Invalid date", "The date picked is not valid", "Milestones before 2022-01-01 cannot be added.");
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.ERROR, "Blank fields", "Fields left blank", "Please enter all milestone information.");
        }
    }

    

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Milestone getMilestone() {
        return milestone;
    }

    public void setMilestone(Milestone milestone) {
        this.milestone = milestone;
    }

    public MainViewController getParentController() {
        return parentController;
    }

    public void setParentController(MainViewController parentController) {
        this.parentController = parentController;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public DaoMilestone getDaoMilestone() {
        return daoMilestone;
    }

    public void setDaoMilestone(DaoMilestone daoMilestone) {
        this.daoMilestone = daoMilestone;
    }

    public DaoProject getDaoProject() {
        return daoProject;
    }

    public void setDaoProject(DaoProject daoProject) {
        this.daoProject = daoProject;
    }

}
