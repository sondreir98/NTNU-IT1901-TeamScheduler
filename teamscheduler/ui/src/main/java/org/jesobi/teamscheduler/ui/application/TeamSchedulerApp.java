package org.jesobi.teamscheduler.ui.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.jesobi.teamscheduler.domain.managers.SchedulerManager;
import org.jesobi.teamscheduler.domain.services.IStorageServiceFactory;
import org.jesobi.teamscheduler.domain.services.SchedulerService;
import org.jesobi.teamscheduler.domain.services.StorageService;
import org.jesobi.teamscheduler.persistence.factories.StorageServiceFactoryImpl;
import org.jesobi.teamscheduler.restapi.client.EventAPIClient;
import org.jesobi.teamscheduler.ui.controllers.TeamSchedulerController;

import java.io.IOException;

/**
 * Main application class for the Team Scheduler JavaFX application.
 * This class initializes and launches the primary user interface, setting up
 * the storage service and domain logic required by the application.
 */
public class TeamSchedulerApp extends Application {

    private static Scene scene;
    private static SchedulerService scheduler;

    /**
     * Initializes and starts the primary stage of the JavaFX application.
     *
     * @param primaryStage the primary stage for this application, onto which
     *                     the application scene can be set.
     * @throws IOException if loading the FXML file fails
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/teamscheduler/ui/TeamScheduler.fxml"));
        Parent root = loader.load();

        IStorageServiceFactory storageFactory = new StorageServiceFactoryImpl();
        StorageService storageService = storageFactory.createStorageService();
        scheduler = new SchedulerManager(storageService);

        TeamSchedulerController controller = loader.getController();
        controller.setSchedulerService(scheduler);
        controller.setEventAPIClient(new EventAPIClient());



        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Team Scheduler");
        primaryStage.show();
    }

    /**
     * Sets the root scene to a new FXML layout.
     *
     * @param fxml the name of the FXML file to load and set as the root
     * @throws IOException if loading the FXML file fails
     */
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Loads an FXML layout from the specified file name.
     *
     * @param fxml the name of the FXML file to load
     * @return the loaded FXML layout as a Parent node
     * @throws IOException if loading the FXML file fails
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TeamSchedulerApp.class.getResource("/ui/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Main entry point for launching the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch();
    }

    /**
     * Returns the primary scheduler service instance for the application.
     * Existist primarily for testing
     *
     * @return the application's SchedulerService instance
     */
    public static SchedulerService getScheduler() {
        return scheduler;
    }
}
