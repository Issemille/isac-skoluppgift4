package se.lu.ics.util;


import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class WindowLoader {

    private Stage stage;
    private FXMLLoader loader;
    private Scene scene;
    private Parent root;

    private String windowTitle;
    private Modality rule;
    
    /**
     *  Detta är en sjukt cursed helper class som jag skrev till vårt förra IS-projekt.
     *  Syftet är att inte behöva skriva samma skit varje gång man ska öppna ett nytt fönster/controller,
     *  utan att man kan göra det på några få rader.
     *  Problemet är att jag inte minns hur den funkar riktigt (den gör det tho).
     * 
     *  @param path Länken till FXML-filen.
     *  @param windowTitle Vad det ska vara för titel på fönstret.
     *  @param windowRule Hur fönstret ska agera.
     **/

    public WindowLoader(String path, String windowTitle, Modality windowRule) {
        this.loader = new FXMLLoader(getClass().getResource(path));
        this.stage = new Stage();

        this.rule = windowRule;
        this.windowTitle = windowTitle;
        this.rule = windowRule;
        stage.initModality(rule);

    }
    
    /*
        Sätter scen och stage till de respektive attributen.
     */
    public void setContext() {
        try {
            this.root = loader.load();
            this.scene = new Scene(root);
            stage.setScene(scene);
        }
        catch (IOException ioException) {
            ioException.getCause();
        }
    }

    public void start() {
        if (stage != null) {
            stage.setTitle(windowTitle);
            stage.show();
        }
    }

    public FXMLLoader getLoader() {
        return loader;
    }

    public void setLoader(FXMLLoader loader) {
        this.loader = loader;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    public Parent getRoot() {
        return root;
    }

    public void setRoot(Parent root) {
        this.root = root;
    }

    public String getWindowTitle() {
        return windowTitle;
    }

    public void setWindowTitle(String windowTitle) {
        this.windowTitle = windowTitle;
    }

}