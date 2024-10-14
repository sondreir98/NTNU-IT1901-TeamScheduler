package ui.utils;

import javafx.scene.control.ComboBox;

/**
 * This util class provides a method to populate a ComboBox in FXML files with quarter-hour intervals.
 */
public class QuarterHourProvider {

    private static void populateComboBox(ComboBox<String> HourQuarterComboBox) {
        for (int hour = 0; hour < 24; hour++) {
            for (int minute = 0; minute < 60; minute += 15) {
                HourQuarterComboBox.getItems().add(String.format("%02d:%02d", hour, minute));
            }
        }
    }

    public static void populateComboBoxes(ComboBox<String> eventStartTimeComboBox, ComboBox<String> eventEndTimeComboBox) {
        eventStartTimeComboBox.getItems().clear();
        eventEndTimeComboBox.getItems().clear();
        populateComboBox(eventStartTimeComboBox);
        populateComboBox(eventEndTimeComboBox);
    }

    public static void populateEndTimes(ComboBox<String> eventStartTimeComboBox, ComboBox<String> eventEndTimeComboBox) {
        eventEndTimeComboBox.getItems().clear();
        for (int i = eventStartTimeComboBox.getSelectionModel().getSelectedIndex() + 1; i < eventStartTimeComboBox.getItems().size(); i++) {
            eventEndTimeComboBox.getItems().add(eventStartTimeComboBox.getItems().get(i));
        }
    }
}
