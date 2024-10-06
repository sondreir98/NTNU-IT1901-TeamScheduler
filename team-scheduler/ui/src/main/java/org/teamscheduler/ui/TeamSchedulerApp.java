package org.teamscheduler.ui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class TeamSchedulerApp extends Application {

    private static Scene scene;
    private static TeamScheduler teamScheduler; // Domenelogikk 

    @Override
    public void start(Stage primaryStage) throws IOException {
        teamScheduler = new TeamScheduler();
        
        // Set up the FXMLLoader and inject the domain logic into the controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/teamscheduler/primary.fxml"));
        Parent root = loader.load();
        PrimaryController controller = loader.getController();
        controller.setTeamScheduler(teamScheduler); // Pass domain logic to controller

        // Set up the scene
        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Team Scheduler");
        primaryStage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TeamSchedulerApp.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    // Getter for domain logic (if needed)
    public static TeamScheduler getTeamScheduler() {
        return teamScheduler;
    }
}
