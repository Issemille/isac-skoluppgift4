package se.lu.ics.controllers;

import java.net.URL;
import java.util.ResourceBundle;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.stage.Stage;
import se.lu.ics.models.Project;
import se.lu.ics.util.AlertBox;
import se.lu.ics.util.StageType;



public class ProjectViewController implements Initializable {

    
    private Stage stage;
    private MainViewController parentContoller;
    private Project project;


    @FXML
    private Button registerProjectButton;

    @FXML
    private Label topLabel;



    @FXML
    private TextField projectNameTextField;

    @FXML
    private TextField projectBudgetTextField;

    @FXML
    private DatePicker projectStartDatePicker;

    @FXML
    private TextField projectExpDurationTextField;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // TextFormatter för att tillåta endast bokstäver i projectNameTextField
         TextFormatter<Integer> durationFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[0-9]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        projectExpDurationTextField.setTextFormatter(durationFormatter);

      
        // TextFormatter för att tillåta endast siffror i projectBudgetTextField
        TextFormatter<Integer> budgetFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[0-9]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        projectBudgetTextField.setTextFormatter(budgetFormatter);

    }

    public void setMode(StageType stageType) {
        if (stageType.equals(StageType.REGISTRATION)) {
            topLabel.setText("Register project");
            registerProjectButton.setOnAction(event -> {
                registerProject();
            });
        }

        else {
            topLabel.setText("Update project");
            registerProjectButton.setText("Update");

            projectNameTextField.setText(getProject().getProjectName());
            projectBudgetTextField.setText(String.valueOf(getProject().getProjectBudget()));
            projectStartDatePicker.setValue(getProject().getStartDate().toLocalDate());
            projectExpDurationTextField.setText(String.valueOf(getProject().getExpDuration()));

            registerProjectButton.setOnAction(event -> {
                if (getProject() != null) {
                    updateProject(getProject());
                }
            });
        }
    }

    void registerProject() {
        if (!projectNameTextField.getText().isEmpty() && !projectBudgetTextField.getText().isEmpty() && 
        projectStartDatePicker.getValue() != null && !projectExpDurationTextField.getText().isEmpty()) {
            try {
                int projectId = (parentContoller.getDaoProject().getLatestProjectId() + 1);

                Project temp = new Project(projectId, projectNameTextField.getText(), 
                java.sql.Date.valueOf(projectStartDatePicker.getValue()), 
                Integer.parseInt(projectExpDurationTextField.getText()),
                    Integer.parseInt(projectBudgetTextField.getText()), null);

                //Registerar konsulten
                parentContoller.getDaoProject().registerProject(temp);

                //Stänger fönstret
                stage.close();
                parentContoller.clearProjectTableViewSearch();

                getParentContoller().getOperationProjectLabel().setText("Registered project " + projectId);
                getParentContoller().getOperationProjectLabel().setVisible(true);
            }

            catch (Exception exception) {

            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.ERROR, "Blank fields", "Fields left blank", "Please enter all milestone information.");
        }
    }

    void updateProject(Project project) {
        if (!projectNameTextField.getText().isEmpty() && !projectBudgetTextField.getText().isEmpty() && 
        projectStartDatePicker.getValue() != null && !projectExpDurationTextField.getText().isEmpty()) {
            try {
                Project reference = getProject();

                Project updated = new Project(reference.getProjectId(), projectNameTextField.getText(), 
                java.sql.Date.valueOf(projectStartDatePicker.getValue()), Integer.parseInt(projectExpDurationTextField.getText()),
                Integer.parseInt(projectBudgetTextField.getText()), null);
                /*
                 *  Få data från den gamla --> 
                 *  sätta in data från den nya
                 */
               parentContoller.getDaoProject().updateProject(updated);

               stage.close();
               parentContoller.clearProjectTableViewSearch();

               getParentContoller().getOperationProjectLabel().setText("Updated project " + project.getProjectId());
               getParentContoller().getOperationProjectLabel().setVisible(true);
              
               
            }

            catch (Exception exception) {
                //Fel
                exception.printStackTrace();
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.ERROR, "Blank fields", "Fields left blank", "Please enter all milestone information.");
        }
    }






    public Stage getStage() {
        return stage;
    }


    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public MainViewController getParentContoller() {
        return parentContoller;
    }

    public void setParentContoller(MainViewController parentContoller) {
        this.parentContoller = parentContoller;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    

}
