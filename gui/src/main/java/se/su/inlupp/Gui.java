package se.su.inlupp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;


public class Gui extends Application {

  @Override
  public void start(Stage stage) {
    MainView mainView = new MainView();
    Scene scene = new Scene(mainView, 1920, 1080);

    stage.setTitle("Subway system simulator");
    stage.setScene(scene);

    stage.setOnCloseRequest(event->{
      if(mainView.getMap().hasUnsavedChanges()){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Unsaved changes");
        alert.setHeaderText("You have unsaved changes");
        alert.setContentText("Do you really want to exit?");

        ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);

        if(result != ButtonType.OK){
          event.consume();
        }


      }
    });

    stage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
