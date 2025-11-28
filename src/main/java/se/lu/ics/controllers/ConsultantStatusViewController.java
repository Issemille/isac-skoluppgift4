package se.lu.ics.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import se.lu.ics.data.DaoProject;
import se.lu.ics.models.Consultant;
import se.lu.ics.models.Project;
import se.lu.ics.util.AlertBox;

public class ConsultantStatusViewController implements Initializable {

    @FXML
    private Label consultantNameLabel;

    @FXML
    private TextField hoursWorkedTextField;

    @FXML
    private Button saveStatusButton;

    
    private Consultant consultant;
    private Project project;
    private MainViewController parentController;
    private Stage stage;
    
    
    private DaoProject daoProject;
    
    public ConsultantStatusViewController() throws IOException {
        daoProject = new DaoProject();
    }
    

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
    }

    /*
     *  Skriver in datan i fönstret när det öppnas.
     */
    public void setData() {
        consultantNameLabel.setText(getConsultant().getFirstName() + " " + getConsultant().getLastName());
        String hoursWorkedString = String.valueOf(getDaoProject().getHoursWorkedAtProjectByConsultant(getConsultant(), getProject()));
        hoursWorkedTextField.setText(hoursWorkedString);
    }

    /*
     *  Spara ändringar gjorda gällande antalet timmar en konsult har arbetat på ett projekt.
     */
    @FXML
    void saveConsultantStatus() {
        if (!hoursWorkedTextField.getText().isEmpty()) {
            int hours = Integer.parseInt(hoursWorkedTextField.getText());

            if (hours > 0) {
                getDaoProject().saveConsultantHoursWorkedStatus(getConsultant(), getProject(), hours);
                getStage().close();
                getParentController().clearProjectTableViewSearch();

                getParentController().getOperationProjectLabel().setText("Updated hours for consultant " + getConsultant().getEmployeeId());
                getParentController().getOperationProjectLabel().setVisible(true);
            }

            else {
                AlertBox alertBox = new AlertBox(AlertType.ERROR, "Numeric error", "Negative hours", "Please enter hours as a positive integer.");
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.ERROR, "Blank fields", "Fields left blank", "Please enter all information.");
        }
    }




    public Consultant getConsultant() {
        return consultant;
    }

    public void setConsultant(Consultant consultant) {
        this.consultant = consultant;
    }

    public MainViewController getParentController() {
        return parentController;
    }

    public void setParentController(MainViewController parentController) {
        this.parentController = parentController;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Stage getStage() {
        return stage;
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public DaoProject getDaoProject() {
        return daoProject;
    }

    public void setDaoProject(DaoProject daoProject) {
        this.daoProject = daoProject;
    }


}
