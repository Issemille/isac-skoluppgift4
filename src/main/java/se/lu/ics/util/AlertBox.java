package se.lu.ics.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;

public class AlertBox {

    AlertType alertType;
    Alert alert;
    String title;
    String headerText;
    ButtonType buttonType;
    String contextText;

    public AlertBox(AlertType alertType, String title, String headerText, String contextText) {
        this.alertType = alertType;
        this.title = title;
        this.headerText = headerText;
        this.contextText = contextText;

        alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contextText);
        alert.showAndWait().ifPresent(action -> {
            if (action == ButtonType.OK) {
                alert.close();
            }
        });
    }

}
