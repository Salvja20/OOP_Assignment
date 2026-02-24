package org.example.oop_assignment;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        MenuBar menuBar = new MenuBar();

        Menu file = new Menu("File");

        Menu edit = new Menu("Edit");


        Menu theme = new Menu("Theme");


        Menu help = new Menu("Help");

        menuBar.getMenus().addAll(file, edit, theme, help);
        menuBar.getStyleClass().add("app-menubar");

        VBox leftSide = new VBox();
        leftSide.getStyleClass().add("profile");

        StackPane profileBox = new StackPane();
        profileBox.getStyleClass().add("profile-Box");
        profileBox.setPrefSize(140,140);


        Image profilePic = new Image(getClass().getResourceAsStream("/muhammed.png"));


        ImageView profileView = new ImageView(profilePic);

        profileView.setFitWidth(120);
        profileView.setFitHeight(120);
        profileView.setPreserveRatio(true);
        profileView.setSmooth(true);

        Label profileHold = new Label("Profile Pic");
        profileHold.getStyleClass().add("profile-Pic");



        profileBox.getChildren().setAll(profileView);

        leftSide.getChildren().add(profileBox);

        TableView<Void> tableView = new TableView<>();
        tableView.getStyleClass().add("app-table");

        TableColumn<Void, String> Id = new TableColumn<>("ID");
        TableColumn<Void, String> fName = new TableColumn<>("First Name");
        TableColumn<Void, String> lName = new TableColumn<>("Last Name");
        TableColumn<Void, String> dept = new TableColumn<>("Department");
        TableColumn<Void, String> major = new TableColumn<>("Major");
        TableColumn<Void, String> email = new TableColumn<>("Email");

        Id.setPrefWidth(60);
        fName.setPrefWidth(130);
        lName.setPrefWidth(130);
        dept.setPrefWidth(140);
        major.setPrefWidth(120);
        email.setPrefWidth(180);

        tableView.getColumns().addAll(Id,fName,lName,dept,major,email);
        tableView.setPlaceholder(new Label("No content in table"));

        StackPane centerPane = new StackPane(tableView);
        centerPane.getStyleClass().add("center-pane");
        StackPane.setMargin(tableView, new Insets(10));

        VBox rightSide = new VBox(12);
        rightSide.getStyleClass().add("right-side");
        rightSide.setPadding(new Insets(14,18,14,18));

        TextField tfFirst = new TextField();
        tfFirst.setPromptText("First Name");

        TextField tfLast = new TextField();
        tfLast.setPromptText("Last Name");

        TextField tfDept = new TextField();
        tfDept.setPromptText("Department");

        TextField tfMajor = new TextField();
        tfMajor.setPromptText("Major");

        TextField tfEmail = new TextField();
        tfEmail.setPromptText("Email");

        TextField tfURL = new TextField();
        tfURL.setPromptText("imageURL");

        tfFirst.getStyleClass().add("side-field");
        tfLast.getStyleClass().add("side-field");
        tfDept.getStyleClass().add("side-field");
        tfMajor.getStyleClass().add("side-field");
        tfEmail.getStyleClass().add("side-field");
        tfURL.getStyleClass().add("side-field");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button clear = new Button("Clear");
        Button add = new Button("Add");
        Button delete = new Button("Delete");
        Button bEdit = new Button("Edit");

        clear.getStyleClass().add("side-button");
        add.getStyleClass().add("side-button");
        delete.getStyleClass().add("side-button");
        bEdit.getStyleClass().add("side-button");

        VBox buttonBox = new VBox(18, clear, add, delete, bEdit);
        buttonBox.setAlignment(Pos.BOTTOM_CENTER);

        rightSide.getChildren().addAll(
                tfFirst, tfLast, tfDept,tfMajor, tfEmail, tfURL, spacer, buttonBox
        );

        BorderPane root = new BorderPane();
        root.getStyleClass().add("app-root");
        root.setTop(menuBar);
        root.setLeft(leftSide);
        root.setCenter(centerPane);
        root.setRight(rightSide);
        Region bottomBar = new Region();
        bottomBar.getStyleClass().add("bottom-bar");
        bottomBar.setPrefHeight(40);
        root.setBottom(bottomBar);
        Scene scene = new Scene(root, 1100, 680);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
            }

    public static void main(String[] args) {
        launch();
    }
}