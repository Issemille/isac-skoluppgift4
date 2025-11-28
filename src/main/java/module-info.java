module sysb23project {

    exports se.lu.ics;

    requires javafx.base;

    requires javafx.fxml;

    requires javafx.controls;

    requires java.sql;

    requires java.desktop;
    
    requires transitive javafx.graphics;

    opens se.lu.ics.controllers to javafx.fxml;
    opens se.lu.ics.models to javafx.base;
}