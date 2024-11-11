package teamscheduler.ui.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import teamscheduler.domain.managers.SchedulerManager;
import teamscheduler.domain.services.IMapEventService;
import teamscheduler.domain.services.SchedulerService;
import teamscheduler.domain.services.StorageService;
import teamscheduler.persistence.implementations.StorageHandler;
import teamscheduler.persistence.mappers.MapEventImpl;
import teamscheduler.ui.api.EventAPIClient;
import teamscheduler.ui.controllers.TeamSchedulerController;

import java.io.IOException;


/**
 * JavaFX App
 */
public class TeamSchedulerApp extends Application {

    private static Scene scene;
    private static SchedulerService scheduler;
    private static EventAPIClient eventAPIClient;

    @Override
    public void start(Stage primaryStage) throws IOException {
        IMapEventService jsonMapper = new MapEventImpl();
        StorageService storageService = new StorageHandler();
        scheduler = new SchedulerManager(storageService);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/teamscheduler/ui/TeamScheduler.fxml"));
        Parent root = loader.load();
        TeamSchedulerController controller = loader.getController();
        controller.setSchedulerService(scheduler); // Pass domain logic to controller
        controller.setEventAPIClient(new EventAPIClient(jsonMapper));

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

    // Getter for domain logic (if needed)
    public static SchedulerService getScheduler() {
        return scheduler;
    }

    public static void main(String[] args) {
        launch();
    }


}
