package se.su.inlupp;

//PROG2 VT2026, Inlämningsuppgift, del 2
//Grupp 46
//Alexander Furu alde8816
//Anna Widman anwi7015
//Victor Damberg vida4417

import java.util.Optional;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

//Inre klass för att hålla data
//Metoderna är public static så att de kan användas överallt utan att instansieras
public class DialogHandler {
    public static class LineInputData {
        int weight;
        public LineInputData(int weight) {
            this.weight = weight;
        }
    }

    //En generel metod som kan användas globalt för att skicka errors
    public static void showErrorAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    //Visar användaren en dialogruta där de måste skriva in data på ett korrekt sätt för att resultatet ska kunna användas till att koppla stationer
    public static Optional<LineInputData> showConnectDialog(String fromName, String toName) {
        Dialog<LineInputData> dialog = new Dialog<>();
        dialog.setTitle("Create connection");
        dialog.setHeaderText("Connect " + fromName + " with " + toName);

        ButtonType okButtonType = new ButtonType("Connect", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField weightField = new TextField();
        weightField.setPromptText("Travel time:");

        grid.add(new Label("Travel time (minutes):"), 0, 1);
        grid.add(weightField, 1, 1);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == okButtonType) {
                String weightString = weightField.getText().trim();

                try {
                    int weight = Integer.parseInt(weightString);
                    if (weight <= 0) {
                        showErrorAlert("Invalid input", "Invalid weight", "Travel time needs to be greater than 0");
                        return null;
                    }
                    return new LineInputData(weight);
                    
                } catch (NumberFormatException e) {
                    showErrorAlert("Invalid input", "Non-numerical weight", "Travel time needs to entered as an Integer");
                    return null;
                }
            }

            return null;
        });

        return dialog.showAndWait();
    }
}
