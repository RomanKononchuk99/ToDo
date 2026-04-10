package com.project.todo;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Controller {
    @FXML
    private Label welcomeText;

    @FXML
    private VBox background;

    @FXML
    private Button menuButton;

    @FXML
    private Button minimalizeButton;

    @FXML
    private Button exitButton;

    @FXML
    private void initialize(){

        Image mainIcon = new Image("file:src/main/resources/images/main_button.png");
        Image exitIcon = new Image("file:src/main/resources/images/exit_button.png");
        Image minimalizeButtonIcon = new Image("file:src/main/resources/images/minimilize_button.png");

        ImageView mainIconView = new ImageView(mainIcon);
        ImageView exitIconView = new ImageView(exitIcon);
        ImageView minimalizeButtonIconView = new ImageView(minimalizeButtonIcon);

        mainIconView.setFitHeight(50);
        mainIconView.setFitWidth(50);

        exitIconView.setFitWidth(25);
        exitIconView.setFitHeight(25);

        minimalizeButtonIconView.setFitHeight(25);
        minimalizeButtonIconView.setFitWidth(25);

        exitButton.setGraphic(exitIconView);
        menuButton.setGraphic(mainIconView);
        minimalizeButton.setGraphic(minimalizeButtonIconView);

    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onExitButtonClick(){
        Platform.exit();
    }

    @FXML
    protected void onminimalizeButtonClick(){
        Stage stage = (Stage) minimalizeButton.getScene().getWindow();
        stage.setIconified(true);
    }



}
