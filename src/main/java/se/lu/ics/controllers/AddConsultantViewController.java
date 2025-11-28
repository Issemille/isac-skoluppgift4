package se.lu.ics.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import se.lu.ics.data.DaoConsultant;
import se.lu.ics.data.DaoProject;
import se.lu.ics.models.Consultant;
import se.lu.ics.models.Project;
import se.lu.ics.util.AlertBox;

public class AddConsultantViewController implements Initializable {

    private MainViewController parentController;
    private Stage stage;
    private DaoConsultant daoConsultant;
    

    private DaoProject daoProject;
    private Project project;

    


    


    public AddConsultantViewController() throws IOException {
        daoConsultant = new DaoConsultant();
        daoProject = new DaoProject();
    }
    
    @FXML
    private TableView<Consultant> consultantsTableView;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantFirstName;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantLastName;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantTitle;

    @FXML
    private TableColumn<Consultant, Integer> tableColumnEmployeeId;

    @FXML
    private Button addConsultantToProjectButton;

    @FXML
    private Label warningLabel;

    @FXML
    private Label addConsultantToProjectLabel;


    

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tableColumnEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        tableColumnConsultantFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        tableColumnConsultantLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        tableColumnConsultantTitle.setCellValueFactory(new PropertyValueFactory<>("title"));

        loadConsultants();
        
    }


    void loadConsultants() {
        try {
            consultantsTableView.setItems(getDaoConsultant().getAllConsultants());
        } 
        
        catch (Exception exception) {
          
        }
    }

    @FXML
    void addConsultantToProject() {
        Consultant selectedConsultant = consultantsTableView.getSelectionModel().getSelectedItem();
        if (selectedConsultant != null) {
            /*
             *  Kollar om konsulten redan är med i projektet, annars går det inte att lägga till.
             */
            if (!getDaoProject().isConsultantAlreadyInProject(selectedConsultant, getProject())) {

            getDaoProject().addConsultantToProject(selectedConsultant, getProject());
            getStage().close();
            parentController.clearProjectTableViewSearch();

            getParentController().getOperationProjectLabel().setText("Added consultant " + selectedConsultant.getEmployeeId() + " to project");
            getParentController().getOperationProjectLabel().setVisible(true);

            }

            else {
                AlertBox alertBox = new AlertBox(AlertType.WARNING, "Duplicate entry", "This consultant already exists in project.", "There cannot be duplicate employees in a project.");
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.ERROR, "Selection error", "No consultant selected", "Please select a consultant from the table.");
        }
    }
    public void setProjectNameLabel (Project project) {
        addConsultantToProjectLabel.setText("Add Consultant to Project: " + project.getProjectName());
      
    }

    public void checkCompanyResources() {
        try {
            int numberOfAllConsultants = getDaoConsultant().getNumberOfConsultants();
            int numberOfConsultantsInProject = getDaoProject().getConsultantsWorkingOnProject(getProject()).size();

            if (numberOfConsultantsInProject > 0 && numberOfAllConsultants > 0) {
                //Undvika dividera med noll
                float fraction = ((float) numberOfConsultantsInProject / numberOfAllConsultants);
                if (fraction >= 0.60){
                    System.out.println("too much!");
                    warningLabel.setVisible(true);
                }

                else {
                    warningLabel.setVisible(false);
                }
            }

            else {
                //Fel, dividerar med noll
                warningLabel.setVisible(false);
            }
        }

        catch (Exception exception) {

        }
        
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

    public DaoConsultant getDaoConsultant() {
        return daoConsultant;
    }

    public void setDaoConsultant(DaoConsultant daoConsultant) {
        this.daoConsultant = daoConsultant;
    }

    public DaoProject getDaoProject() {
        return daoProject;
    }

    public void setDaoProject(DaoProject daoProject) {
        this.daoProject = daoProject;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

}
