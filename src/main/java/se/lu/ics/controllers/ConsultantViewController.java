package se.lu.ics.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.stage.Stage;
import se.lu.ics.models.Consultant;
import se.lu.ics.util.StageType;


public class ConsultantViewController implements Initializable {



    private Stage stage;
    private Consultant consultant;


    /*
     *  TextFields 
     */
    @FXML
    private TextField consultantFirstNameTextField;

    @FXML
    private TextField consultantLastNameTextField;

    @FXML
    private TextField consultantTitleTextField;

    @FXML
    private TextField consultantDivisionTextField;


    @FXML
    private Button registerConsultantButton;

    @FXML
    private Label topLabel;



    
    private MainViewController parentController; 



    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        /*
         *  TextFormatter för att tillåta endast bokstäver i consultantFirstNameTextField
         */
        TextFormatter<String> firstNameFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[a-zA-Z .]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        consultantFirstNameTextField.setTextFormatter(firstNameFormatter);

        /*
         *  TextFormatter för att tillåta endast bokstäver i consultantLastNameTextField
         */
        TextFormatter<String> lastNameFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[a-zA-Z .]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        consultantLastNameTextField.setTextFormatter(lastNameFormatter);

        /*
         *  TextFormatter för att tillåta endast bokstäver i consultantTitleTextField
         */
        TextFormatter<String> titleFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[a-zA-Z .]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        consultantTitleTextField.setTextFormatter(titleFormatter);

        /*
         *  TextFormatter för att tillåta endast bokstäver i consultantDivisionTextField
         */
        TextFormatter<String> divisionFormatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("[a-zA-Z .]*")) {
                return change; // Tillåt ändringen
            }
            return null; // Avvisa ändringen
        });
        
        consultantDivisionTextField.setTextFormatter(divisionFormatter);
    }




    void registerConsultant() {
        /*
         *  Jävligt fult sätt att kolla detta på, kan fixas senare.
         *  Typ hade man kunnat göra en multicheck som tar en array av textfields och kollar så att ingen 
         *  av de är null. Man får inte specifika fel då, men det är mycket effektivare i längden.
         */
        if (!consultantFirstNameTextField.getText().isEmpty() && !consultantLastNameTextField.getText().isEmpty() && 
        !consultantDivisionTextField.getText().isEmpty() && !consultantTitleTextField.getText().isEmpty()) {
            try {
                /*
                 *  ID på den nya konsulten blir det senaste tillagda ID:t + 1 
                 *  Måste göra en guard som kollar att ID:t inte finns redan.
                 */
                int employeeId = (parentController.getDaoConsultant().getLatestEmpoyeeId()) + 1;

                Consultant temp = new Consultant(consultantFirstNameTextField.getText(), 
                consultantLastNameTextField.getText(), employeeId, consultantTitleTextField.getText(), 
                consultantDivisionTextField.getText(), null);

                //Registerar konsulten
                parentController.getDaoConsultant().registerConsultant(temp);

                //Stänger fönstret
                stage.close();
                parentController.clearEmployeeTableViewSearch();

                getParentController().getOperationConsultantLabel().setText("Registered consultant " + temp.getEmployeeId());
                getParentController().getOperationConsultantLabel().setVisible(true);

            }

            catch (Exception exception) {
                //Fel
                exception.printStackTrace();
            }
        }

        else {
            //Fel
        }
    }

    void updateConsultant(Consultant consultant) {
        if (!consultantFirstNameTextField.getText().isEmpty() && !consultantLastNameTextField.getText().isEmpty() && 
        !consultantDivisionTextField.getText().isEmpty() && !consultantTitleTextField.getText().isEmpty()) {
            try {
                Consultant reference = getConsultant();

                Consultant updated = new Consultant(consultantFirstNameTextField.getText(),
                consultantLastNameTextField.getText(), reference.getEmployeeId(), consultantTitleTextField.getText(),
                consultantDivisionTextField.getText(), null);
                /*
                 *  Få data från den gamla --> 
                 *  sätta in data från den nya
                 */
               parentController.getDaoConsultant().updateConsultant(updated);

               stage.close();
               parentController.clearEmployeeTableViewSearch();

               getParentController().getOperationConsultantLabel().setText("Updated consultant " + consultant.getEmployeeId());
               getParentController().getOperationConsultantLabel().setVisible(true);
               
            }

            catch (Exception exception) {
                //Fel
                exception.printStackTrace();
            }
        }
    }

    /**
     *  Förändrar utseende och funktion på knapparna beroende på vilken {@StageType} det är.
     *  @param stageType Berättar om fönstret ska registrera eller uppdatera.
     **/
    public void setMode(StageType stageType) {
        if (stageType.equals(StageType.REGISTRATION)) {
            /*
             *  De grafiska förändringarna. 
             */
            topLabel.setText("Register consultant");
            registerConsultantButton.setText("Register");
            /*
             *  De funktionella förändringarna. 
             */
            registerConsultantButton.setOnAction(event -> {
                registerConsultant();
            });
        }

        else {
            topLabel.setText("Update consultant");
            registerConsultantButton.setText("Update");
            /*
             *  Man kan eventuellt lägga en null check även här, trots att det görs i metoden tidigare. 
             */
            consultantFirstNameTextField.setText(getConsultant().getFirstName());
            consultantLastNameTextField.setText(getConsultant().getLastName());
            consultantTitleTextField.setText(getConsultant().getTitle());
            consultantDivisionTextField.setText(getConsultant().getDivision());

            registerConsultantButton.setOnAction(event -> {
                updateConsultant(getConsultant());
                
            });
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

    public Consultant getConsultant() {
        return consultant;
    }

    public void setConsultant(Consultant consultant) {
        this.consultant = consultant;
    }


    

}
