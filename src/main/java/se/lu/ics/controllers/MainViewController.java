package se.lu.ics.controllers;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.util.Callback;
import se.lu.ics.data.DaoConsultant;
import se.lu.ics.data.DaoMetaData;
import se.lu.ics.data.DaoMilestone;
import se.lu.ics.data.DaoProject;
import se.lu.ics.models.Consultant;
import se.lu.ics.models.Milestone;
import se.lu.ics.models.Project;
import se.lu.ics.util.AlertBox;
import se.lu.ics.util.ConsultantCell;
import se.lu.ics.util.StageType;
import se.lu.ics.util.WindowLoader;

public class MainViewController implements Initializable {


    @FXML
    private TabPane tabPane;


    /*
     *  Alla komponenter som har med TableView att göra -->  
     */

    @FXML
    private TableView<Consultant> consultantsTableView;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantDivision;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantFirstName;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantLastName;

    @FXML
    private TableColumn<Consultant, String> tableColumnConsultantTitle;

    @FXML
    private TableColumn<Consultant, Integer> tableColumnEmployeeId;



    @FXML
    private TableView<Project> projectsTableView;

    @FXML
    private TableColumn<Project, Integer> tableColumnProjectId;

    @FXML
    private TableColumn<Project, String> tableColumnProjectName;

    @FXML
    private TableColumn<Project, Integer> tableColumnProjectBudget;

    @FXML
    private TableColumn<Project, java.sql.Date> tableColumnProjectStartDate;

    @FXML
    private TableColumn<Project, Integer> tableColumnProjectExpDuration;


    @FXML
    private TableView<Milestone> milestonesTableView;

    @FXML
    private TableColumn<Milestone, Integer> tableColumnMilestoneId;

    @FXML
    private TableColumn<Milestone, String> tableColumnMilestoneName;

    @FXML
    private TableColumn<Milestone, Date> tableColumnMilestoneDate;

    @FXML
    private TableColumn<Milestone, String> tableColumnMilestoneDescription;

    

   


    @FXML
    private TextField employeeIdTextField;

    @FXML
    private TextField projectTextField;


    /*
     *  Knappar 
     */

    @FXML
    private Button searchEmployeeIdButton;

    @FXML
    private Button clearEmployeeButton;

    @FXML
    private Button consultantStatusButton;

    @FXML
    private Button registerMilestoneToProjectButton;

    @FXML
    private Button filterConsultantByTitleButton;

    @FXML
    private Button findHardestWorkingConsultantButton;

    @FXML
    private Button registerConsultantButton;

    @FXML
    private Button updateConsultantButton;

    @FXML
    private Button removeConsultantButton;

    @FXML
    private Button removeMilestoneFromProjectButton;



    @FXML
    private Button clearProjectsButton;

    @FXML
    private Button registerProjectButton;

    @FXML
    private Button updateProjectButton;

    @FXML 
    private Button removeProjectButton;

    @FXML
    private Button addConsultantToProjectButton;

    @FXML
    private Button removeConsultantFromProjectButton;

    @FXML
    private Button registerMilestoneButton;

    @FXML
    private Button threeProjectsOrLessButton;

    @FXML
    private Button projectsInvolvingAllConsultantButton;




    /*
     *  ComboBox 
     */

    @FXML
    private ComboBox<String> titleComboBox;

    /*
     *  Labels 
     */

    @FXML
    private Label showingLabel;

    @FXML
    private Label totalMilestonesForProjectLabel;

    @FXML
    private Label hoursWorkedLabel;

    @FXML
    private Label operationConsultantLabel;

    @FXML
    private Label operationProjectLabel;



   


@FXML
   private TableView<String>  metaDataTableView;

   @FXML
   private Button viewMetaData;

   @FXML
   private Button viewAllTablesInExcel;

   @FXML
   private ComboBox<String> metaDataComboBox;

   @FXML
   private TableColumn<String, String> metaDataColumn;

 

    @FXML
    private ListView<Consultant> consultantsWorkingListView;

    private DaoConsultant daoConsultant;
    private DaoProject daoProject;
    private DaoMilestone daoMilestone;

    
    private Project selectedProject;
    private DaoMetaData daoMetaData;


    public MainViewController()  {
        try {
            daoConsultant = new DaoConsultant();
            daoProject = new DaoProject();
            daoMilestone = new DaoMilestone();
            daoMetaData = new DaoMetaData();
            
        }
        
        catch (IOException eIoException) {
            // FELMEDDELANDE
            eIoException.printStackTrace();
        }
    }


    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {

        metaDataColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue()));
        
        /*
         *  Sätter alla kolumner till respektive värden genom CellValueFactories för konsulterna.
         */
        tableColumnEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        tableColumnConsultantFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        tableColumnConsultantLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        tableColumnConsultantTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        tableColumnConsultantDivision.setCellValueFactory(new PropertyValueFactory<>("division"));

        /*
         *  Sätter alla kolumner genom CellValueFactories för projekten.
         */
        tableColumnProjectId.setCellValueFactory(new PropertyValueFactory<>("projectId"));
        tableColumnProjectName.setCellValueFactory(new PropertyValueFactory<>("projectName"));
        tableColumnProjectBudget.setCellValueFactory(new PropertyValueFactory<>("projectBudget"));
        tableColumnProjectStartDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        tableColumnProjectExpDuration.setCellValueFactory(new PropertyValueFactory<>("expDuration"));

        /*
         *  Sätter alla kolumner för Milestone. 
         */
        tableColumnMilestoneId.setCellValueFactory(new PropertyValueFactory<>("milestoneId"));
        tableColumnMilestoneName.setCellValueFactory(new PropertyValueFactory<>("milestoneName"));
        tableColumnMilestoneDate.setCellValueFactory(new PropertyValueFactory<>("milestoneDate"));
        tableColumnMilestoneDescription.setCellValueFactory(new PropertyValueFactory<>("milestoneDescription"));

        populateMetaDataComboBox();

        

        /*
         *  ChangeListener för Projects.
         */
        projectsTableView.getSelectionModel().selectedIndexProperty().addListener((observable, oldValue, project) -> {
                Project item = projectsTableView.getSelectionModel().getSelectedItem();
                if (item != null) {
                    consultantsWorkingListView.setItems(getDaoProject().getConsultantsWorkingOnProject(item));
                    milestonesTableView.setItems(getDaoProject().getMilestones(item));
                    setSelectedProject(item);

                    //Text som visar antalet milestones
                    totalMilestonesForProjectLabel.setVisible(true);
                    viewMilestonesForProject(item);

                }
                
        });

        consultantsTableView.getSelectionModel().selectedIndexProperty().addListener((observable, oldValue, consultant) -> {
            Consultant employee = consultantsTableView.getSelectionModel().getSelectedItem();
            if (employee != null) {
                setHoursWorkedLabel(employee);
            }

            else {
                setHoursWorkedLabel(null);
            }
            
        });

        /*
         *  CellFactory 
         */
        consultantsWorkingListView.setCellFactory(new Callback<ListView<Consultant>, ListCell<Consultant>>() {
            @Override
            public ListCell<Consultant> call(ListView<Consultant> param) {
                return new ConsultantCell();
            }
        });


        TextFormatter<Integer> employeeIdFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        employeeIdTextField.setTextFormatter(employeeIdFormatter);

        //projectTextField should only accept numbers using textformatter
        TextFormatter<Integer> projectFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        
        projectTextField.setTextFormatter(projectFormatter);


        /*
         *  Laddar data till tabellerna.
         */
        loadConsultants();
        loadProjects();
        loadMilestones();


        updateTitleComboBox();

        updateShowingLabel();
        
    }


    /**
     *  Laddar alla konsulter till TableView för konsulter.
     **/
    void loadConsultants() {
        try {
            consultantsTableView.setItems(getDaoConsultant().getAllConsultants());
        } 
        
        catch (Exception exception) {
          
        }
    }

    /**
     *  Uppdaterar TableView genom att först rensa den. Görs efter varje CRUD-operation är tanken.
     **/
    void updateEmployeeTableView() {
        consultantsTableView.getItems().clear();
        loadConsultants();
        operationConsultantLabel.setVisible(false);
    }

    @FXML
    void findEmployeeById() {
        if (!employeeIdTextField.getText().isEmpty()) {
            int id  = Integer.parseInt(employeeIdTextField.getText());
            /*
             *  Även göra en check på att texten/id faktiskt är numeriskt? 
             */
            try {
               updateEmployeeTableView();
               Consultant consultant =  getDaoConsultant().findConsultantById(id);
               ObservableList<Consultant> temp = FXCollections.observableArrayList();
               temp.add(consultant);
               consultantsTableView.setItems(temp);

               updateShowingLabel();
            }
            
            catch (Exception e) {
                
                //FELMEDDELANDE
            }
        }

        else {
            //Fel - får inte vara blank.
        }
    }

    
    /*
     *  Filtrera konsulterna utifrån deras titel. 
     */
    @FXML
    void filterConsultantByTitle() {
        if (titleComboBox.getSelectionModel().getSelectedItem() != null) {
            String item = titleComboBox.getSelectionModel().getSelectedItem().toString();

            consultantsTableView.getItems().clear();
            consultantsTableView.setItems(getDaoConsultant().findConsultantByTitle(item));

            updateShowingLabel();
        }

        else {
            //Fel - får inte vara null
        }
    }

    @FXML
    void findHardestWorkingConsultant() {
        ObservableList<Consultant> temp = FXCollections.observableArrayList();
        try {
            temp.add(getDaoConsultant().getHardestWorkingConsultant());
            consultantsTableView.setItems(temp);
            updateShowingLabel();
            
        }

        catch (Exception exception) {
            //FELMEDDELANDE
        }
    }

    /*
     *  Uppdaterar alla alternativen som finns tillgängliga.
     *  ----
     *  Verkar finnas en liten, ofarlig bugg när man tar bort en konsult.
     *  Det blir en blank plats i ComboBoxen som inte bör vara där.
     */
    void updateTitleComboBox() {
        try {
            titleComboBox.getItems().clear();
            titleComboBox.setItems(getDaoConsultant().getUniqueTitles());
        }

        catch (Exception exception) {
            //FELMEDDELANDE
        }
    }

    void updateShowingLabel() {
        try {
            showingLabel.setText("Showing " + consultantsTableView.getItems().size() + " / " + getDaoConsultant().getNumberOfConsultants() + " consultants");
        }

        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @FXML
    void clearEmployeeTableViewSearch() {
        
        //Rensar alla textfält
        employeeIdTextField.clear();

        //Rensar och fyller på igen.
        updateEmployeeTableView();
        updateTitleComboBox();
        loadConsultants();

        updateShowingLabel();

    }

    @FXML
    void openConsultantRegistrationWindow() {
        Consultant selecteConsultant = consultantsTableView.getSelectionModel().getSelectedItem();
        if (selecteConsultant == null) {
            /*
            *  Öppnar nytt fönster för registrering.
            */
            WindowLoader windowLoader = new WindowLoader("/fxml/ConsultantView.fxml", "Register consultant", Modality.APPLICATION_MODAL);
            windowLoader.setContext();
            ConsultantViewController consultantViewController = windowLoader.getLoader().getController();
            consultantViewController.setParentController(this);
            consultantViewController.setStage(windowLoader.getStage());
            consultantViewController.setMode(StageType.REGISTRATION);
            windowLoader.start();
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Consultant already selected", "You have selected an existing consultant", 
            "Please clear the current employee selection.");
        }
        

    }

    @FXML
    void openConsultantUpdateWindow() {
        /*
         *  Man hade också kunnat göra en ChangeListener som kollar om det finns ett valt föremål,
         *  annars går inte knappen "Update" inte att klicka på över huvud taget.
         */
        Consultant item = consultantsTableView.getSelectionModel().getSelectedItem();
        if (item != null) {     
        /*
         *  Öppnar fönstret för uppdatering.
         */
        WindowLoader windowLoader = new WindowLoader("/fxml/ConsultantView.fxml", "Update consultant", Modality.APPLICATION_MODAL);
        windowLoader.setContext();
        ConsultantViewController consultantViewController = windowLoader.getLoader().getController();

        //Ger informationen till controllern
        consultantViewController.setConsultant(item);
        consultantViewController.setParentController(this);
        consultantViewController.setStage(windowLoader.getStage());
        consultantViewController.setMode(StageType.UPDATE);
        windowLoader.start();

        System.out.println(consultantViewController.getConsultant().getEmployeeId());

        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select consultant", 
            "No consultant selected", "Please select a consultant from the table.");
        }
    }

    /*
     *  Tar bort en konsult. 
     */
    @FXML
    void removeConsultant() {
        /*
         *  Consultant blir det valda föremålet i TableView.
         */
        Consultant consultant = consultantsTableView.getSelectionModel().getSelectedItem();
        
        //Om vi får tid över hade det varit en bra ide att ha en grafisk guard som frågar typ "är du säker?".
        if (consultant != null) {
            try {
                getDaoConsultant().removeConsultant(consultant);
                clearEmployeeTableViewSearch();

                operationConsultantLabel.setText("Removed consultnant " + consultant.getEmployeeId());
                operationConsultantLabel.setVisible(true);
            }
    
            catch (Exception exception) {
                //Fel
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select consultant", 
            "No consultant selected", "Please select a consultant from the table.");
        }
    }



    /*
     *
     *  -- PROJEKT --
     * 
     *  
     */

     
    /**
     *  Laddar alla projecter till TableView för projekt.
     **/
    void loadProjects() {
        try {
            projectsTableView.setItems(getDaoProject().getAllProjects());
        } 
        
        catch (Exception exception) {
           
        }
    }

    void viewMilestonesForProject(Project project) {
        try {
            milestonesTableView.setItems(getDaoMilestone().getMilestonesForProject(project));
            int size = getDaoMilestone().getMilestonesForProject(project).size();
            totalMilestonesForProjectLabel.setText("Milestones for this project: " + size);
        }

        catch (Exception exception) {
            
        }
    }


    @FXML
    void findProjectById() {
        if (!projectTextField.getText().isEmpty()) {
            int id  = Integer.parseInt(projectTextField.getText());
            /*
             * 
             */
            try {
               updateEmployeeTableView();
               Project project =  getDaoProject().findProjectById(id);
               ObservableList<Project> temp = FXCollections.observableArrayList();
               temp.add(project);
               projectsTableView.setItems(temp);

               updateShowingLabel();

               milestonesTableView.getItems().clear();
            }
            
            catch (Exception e) {
                //FELMEDDELANDE
            }
        }

        else {
            //Fel - får inte vara blank.
        }
    }

    @FXML
    void clearProjectTableViewSearch() {
        //Rensar alla textfält
        projectTextField.clear();

        //Rensar och fyller på igen.
        updateEmployeeTableView();
        loadProjects();

        consultantsWorkingListView.getItems().clear();
        loadMilestones();

        selectedProject = null;

        totalMilestonesForProjectLabel.setVisible(false);

        milestonesTableView.getItems().clear();

        operationProjectLabel.setVisible(false);
    }

    @FXML
    void openProjectRegisterWindow() {
        if (getSelectedProject() == null) {
            /*
            *  Öppnar nytt fönster för registrering.
            */
            WindowLoader windowLoader = new WindowLoader("/fxml/ProjectView.fxml", "Register project", Modality.APPLICATION_MODAL);
            windowLoader.setContext();
            ProjectViewController projectViewController = windowLoader.getLoader().getController();
            projectViewController.setParentContoller(this);
            
            projectViewController.setStage(windowLoader.getStage());
            projectViewController.setMode(StageType.REGISTRATION);
            windowLoader.start();
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Project already selected", "You have selected an existing project", 
            "Please clear the current project selection.");
        }
        
    }

    @FXML
    void openProjectUpdateWindow() {
        Project item = projectsTableView.getSelectionModel().getSelectedItem();
        if (item != null) {
        /*
         *  Öppnar nytt fönster för registrering.
         */
        WindowLoader windowLoader = new WindowLoader("/fxml/ProjectView.fxml", "Update project", Modality.APPLICATION_MODAL);
        windowLoader.setContext();
        ProjectViewController projectViewController = windowLoader.getLoader().getController();
        projectViewController.setProject(item);
        projectViewController.setParentContoller(this);
        
        projectViewController.setStage(windowLoader.getStage());
        projectViewController.setMode(StageType.UPDATE);
        windowLoader.start();

        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select project", 
            "No project selected", "Please select a project from the table.");
        }
    }

    @FXML
    void removeProject() {
        /*
         *  Consultant blir det valda föremålet i TableView.
         */
        Project project = projectsTableView.getSelectionModel().getSelectedItem();
        
        //Om vi får tid över hade det varit en bra ide att ha en grafisk guard som frågar typ "är du säker?".
        if (project != null) {
            try {
                getDaoProject().removeProject(project);
                clearProjectTableViewSearch();
                setSelectedProject(null);

                operationProjectLabel.setText("Removed project " + project.getProjectId());
                operationProjectLabel.setVisible(true);

                milestonesTableView.getItems().clear();
              
            }
    
            catch (Exception exception) {
                //Fel
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select project", 
            "No project selected", "Please select a project from the table.");
        }
    }

    @FXML
    void openAddConsultantToProjectWindow() {
        Project project = projectsTableView.getSelectionModel().getSelectedItem();
        if (project != null) {
        /*
         *  Öppnar nytt fönster för att lägga till en konsult.
         */
        WindowLoader windowLoader = new WindowLoader("/fxml/AddConsultantView.fxml", "Add Consultant to Project", Modality.APPLICATION_MODAL);
        windowLoader.setContext();
        AddConsultantViewController addConsultantViewController = windowLoader.getLoader().getController();
        addConsultantViewController.setParentController(this);
        addConsultantViewController.setStage(windowLoader.getStage());
        addConsultantViewController.setProject(project);
        addConsultantViewController.setProjectNameLabel(project);

        addConsultantViewController.checkCompanyResources();
        
        windowLoader.start();

        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select project", 
            "No project selected", "Please select a project from the table.");
        }
    }

    @FXML 
    void removeConsultantFromProject() {
        Consultant consultant = consultantsWorkingListView.getSelectionModel().getSelectedItem();
        if (consultant != null) {
            getDaoProject().removeConsultantFromProject(consultant, selectedProject);

            clearProjectTableViewSearch();
            setSelectedProject(null);

            operationProjectLabel.setText("Removed " + consultant.getEmployeeId() + " from project");
            operationProjectLabel.setVisible(true);
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select consultant", 
            "No consultant selected", "Please select a consultant from the list.");
        }
    }

    @FXML
    void openConsultantStatusWindow() {
        Consultant consultant = consultantsWorkingListView.getSelectionModel().getSelectedItem();
        if (selectedProject != null && consultant != null) {
            /*
            *  Öppnar nytt fönster för att lägga till en konsult.
            */
            WindowLoader windowLoader = new WindowLoader("/fxml/ConsultantStatusView.fxml", "Edit consultant status", Modality.APPLICATION_MODAL);
            windowLoader.setContext();
            ConsultantStatusViewController consultantStatusViewController = windowLoader.getLoader().getController();
            consultantStatusViewController.setParentController(this);
            consultantStatusViewController.setProject(selectedProject);
            consultantStatusViewController.setConsultant(consultant);
            consultantStatusViewController.setStage(windowLoader.getStage());

            consultantStatusViewController.setData();

            
        
            windowLoader.start();
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select consultant", 
            "No consultant selected", "Please select a consultant from the list.");
        }
    }

     /*
      *     -- MILESTONE -- 
      */
    void loadMilestones() {
        try {
            milestonesTableView.setItems(getDaoMilestone().getAllMilestones());
        }

        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @FXML
    void openMilestoneRegistrationWindow() {
        if (selectedProject != null) {
            WindowLoader windowLoader = new WindowLoader("/fxml/MilestoneView.fxml", "Add Milestone", Modality.APPLICATION_MODAL);
            windowLoader.setContext();
            MilestoneViewController milestoneViewController = windowLoader.getLoader().getController();
            milestoneViewController.setParentController(this);
            milestoneViewController.setProject(selectedProject);
            System.out.println(getDaoProject().getProjectNumber(selectedProject));
            milestoneViewController.setStage(windowLoader.getStage()); 
            
            windowLoader.start();
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select project", 
            "No project selected", "Please select a project from the table.");
        }
        

    }

    @FXML
    void removeMilestoneFromProject() {
        Milestone milestone = milestonesTableView.getSelectionModel().getSelectedItem();
        if (milestone != null) {
            if (getSelectedProject() != null) {
                getDaoMilestone().removeMilestoneFromProject(milestone, selectedProject);
            
                clearProjectTableViewSearch();
                loadProjects();
                loadMilestones();

                operationProjectLabel.setText("Removed milestone " + milestone.getMilestoneId());
                operationProjectLabel.setVisible(true);
            }

            else {
                AlertBox alertBox = new AlertBox(AlertType.WARNING, "No project selected", 
                "No project selected", "Please select a project from the table.");  
            }
        }

        else {
            AlertBox alertBox = new AlertBox(AlertType.WARNING, "Select milestone", 
            "No milestone selected", "Please select a milestone from the table.");
        }
    }

    @FXML
    void getConsultantsWorkingOnLessThanFourProjects() {
        try {
            consultantsTableView.setItems(getDaoConsultant().getConsultantsWorkingOnThreeProjectsOrLess());
            updateShowingLabel();
        }

        catch (Exception exception) {

        }
    }

    void setHoursWorkedLabel(Consultant consultant) {
        int totalHoursCombinedWorked = getDaoConsultant().getCombinedTotalHours();
        if (consultant != null) {
           
            hoursWorkedLabel.setText("Hours worked: " + getDaoConsultant().getTotalHoursWorked(consultant) + " (" + totalHoursCombinedWorked + ")");
        }

        else {
            hoursWorkedLabel.setText("Hours worked: " + totalHoursCombinedWorked + " (" + totalHoursCombinedWorked + ")");
        }
    }

    @FXML 
    void getProjectsInvolvingAllConsultants() {
        try {
            projectsTableView.setItems(getDaoProject().getProjectsInvolvingAllConsultants());
            
        }

        catch (Exception exception) {

        }
    }

    @FXML
    public void handleViewButtonAction(ActionEvent event) throws Exception {
        String selectedMethod = metaDataComboBox.getValue();
        ObservableList<String> results = FXCollections.observableArrayList(); // Create an ObservableList to hold results
    
        switch (selectedMethod) {
            case "Show Table with most Rows":
                String result = daoMetaData.nameAndNumberOfRowsOfTableWithMostRows();
                results.add(result); // Add the single result to the ObservableList
                break;
            case "Show all Check Constraints":
                results = daoMetaData.getAllCheckConstraints(); // Capture the result
                break;
            case "Show all Primary Key Constraints":
                results = daoMetaData.getAllPrimaryKeyConstraints(); // Capture the result
                break;
            case "Show all Non-Integer Columns in Consultant Table":
                results = daoMetaData.getNonIntegerColumnsInConsultantTable(); // Capture the result
                break;
            case "Show all Columns":
                results = daoMetaData.getAllColumns(); // Capture the result
            default:
                // Handle no selection or show an error message
                break;
        }
        
        // Set the results to the metaDataTableView
        metaDataTableView.setItems(results); // Set the ObservableList to the TableView
    }
    
    @FXML
    public void viewAllTablesInExcel() {
        daoMetaData.openExcelFile();
    }

    void populateMetaDataComboBox() {
        ObservableList<String> metaDataOptions = FXCollections.observableArrayList();
        metaDataOptions.add("Show Table with most Rows");
        metaDataOptions.add("Show all Check Constraints");
        metaDataOptions.add("Show all Primary Key Constraints");
        metaDataOptions.add("Show all Non-Integer Columns in Consultant Table");
        metaDataOptions.add("Show all Columns");
        metaDataComboBox.setItems(metaDataOptions);
    }



    /*
     *  Får se om denna ens används framöver.
     */
    public TableView<Consultant> getconsultantsTableView() {
        return consultantsTableView;
    }

    public DaoConsultant getDaoConsultant() {
        return daoConsultant;
    }

    public DaoProject getDaoProject() {
        return daoProject;
    }

    public Project getSelectedProject() {
        return selectedProject;
    }


    public void setSelectedProject(Project selectedProject) {
        this.selectedProject = selectedProject;
    }

    public DaoMilestone getDaoMilestone() {
        return daoMilestone;
    }

    public void setDaoMilestone(DaoMilestone daoMilestone) {
        this.daoMilestone = daoMilestone;
    }

    public Label getOperationConsultantLabel() {
        return operationConsultantLabel;
    }

    public void setOperationConsultantLabel(Label operationConsultantLabel) {
        this.operationConsultantLabel = operationConsultantLabel;
    }

    
    public Label getOperationProjectLabel() {
        return operationProjectLabel;
    }

    public void setOperationProjectLabel(Label operationProjectLabel) {
        this.operationProjectLabel = operationProjectLabel;
    }

}
