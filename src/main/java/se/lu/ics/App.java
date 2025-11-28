package se.lu.ics;

import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import se.lu.ics.controllers.MainViewController;



public class App extends Application{

     @Override
    public void start(Stage primaryStage) throws Exception {
        URL location = getClass().getResource("/fxml/MainView.fxml");
        FXMLLoader loader = new FXMLLoader(location);

        AnchorPane root = loader.load();
        Scene scene = new Scene(root);

        @SuppressWarnings("unused")
        MainViewController mainViewController = loader.getController();

        primaryStage.setScene(scene);
        primaryStage.setTitle("ArcticByte Consulting");

        primaryStage.show();
        
    }

    public static void main(String[] args) {
        launch();
    }

}

