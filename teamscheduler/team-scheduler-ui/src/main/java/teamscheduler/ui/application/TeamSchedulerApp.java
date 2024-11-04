package teamscheduler.ui.application;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import teamscheduler.domain.managers.SchedulerManager;
import teamscheduler.domain.services.SchedulerService;
import teamscheduler.domain.services.StorageService;
import persistence.implementations.StorageHandler;
import teamscheduler.ui.controllers.TeamSchedulerController;


/**
 * JavaFX App
 */
public class TeamSchedulerApp extends Application {

    private static Scene scene;
    private static SchedulerService scheduler; // Domenelogikk 

    @Override
    public void start(Stage primaryStage) throws IOException {
        StorageService storageService = new StorageHandler();
        scheduler = new SchedulerManager(storageService);
        
        // Set up the FXMLLoader and inject the domain logic into the controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/teamscheduler/ui/TeamScheduler.fxml"));
        Parent root = loader.load();
        
        TeamSchedulerController controller = loader.getController();
        controller.setSchedulerService(scheduler); // Pass domain logic to controller

        
        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Team Scheduler");
        primaryStage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TeamSchedulerApp.class.getResource("/ui/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

    // Getter for domain logic (if needed)
    public static SchedulerService getScheduler() {
        return scheduler;
    }
}
