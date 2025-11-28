package se.lu.ics.util;

import javafx.scene.control.ListCell;
import se.lu.ics.models.Consultant;

public class ConsultantCell extends ListCell<Consultant> {
    @Override
    public void updateItem(Consultant consultant, boolean empty) {
        super.updateItem(consultant, empty);

        if (consultant == null || empty) {
            setText(null);
        } 
        
        else {
            setText(consultant.getFirstName() + " " + consultant.getLastName());
        }
    }
}