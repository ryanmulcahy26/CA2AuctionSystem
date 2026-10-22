package org.example.campsitemanagementsystem;

import javafx.fxml.FXMLLoader;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private LinkedList<String> data = new LinkedList<>();
    private ManagementSystem Manager = new ManagementSystem();
    private HelloController controller = new HelloController();



    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("/Campsite2.fxml")
        );

        Scene scene = new Scene(loader.load(), 1000, 700);

        stage.setTitle("Campsite Management System");
        stage.setScene(scene);
        stage.show();
    }

    public BorderPane createMainMenu(){
        BorderPane mainMenu = new BorderPane();
        HBox titleBox = new HBox();
        Label title =  new Label("Campsite Management System");
        titleBox.getChildren().add(title);
        titleBox.setAlignment(Pos.CENTER);
        mainMenu.setTop(titleBox);

        VBox menuOptions = new VBox(7);
        Button addCampsite = new Button("Add Campsite");
        Button addGuest = new Button("Add Guest");
        Button addBooking = new Button("Add Booking");
        Button campsiteMenu = new Button("Campsite Menu");
        Button viewGuests = new Button("View Guests");
        Button viewBookings = new Button("View Bookings");
        Button cancelBooking = new Button("Cancel Booking");
        Button saveData = new Button("Save Guest and Campsite Data");
        Button loadData = new Button("Load Guest and Campsite Data");
        Button resetGuest = new Button("Reset Guest Data");
        Button resetCampsite = new Button("Reset Campsite Data");
        addCampsite.setOnAction(e -> mainMenu.setCenter(onAddCampsite()));
        addGuest.setOnAction(e -> mainMenu.setCenter(onAddGuest()));
        Button exit = new Button("Exit");
        menuOptions.getChildren().addAll(addCampsite, addGuest, addBooking, campsiteMenu,viewGuests,viewBookings,cancelBooking,saveData,loadData,resetGuest,resetCampsite,exit);
        mainMenu.setLeft(menuOptions);
        return mainMenu;
    }

    public HBox onAddCampsite(){
        HBox firstScreen = new HBox(10);
        VBox leftColumn = new VBox(5);
        TextArea campName = new TextArea();
        campName.setPromptText("Enter Campsite Name: ");
        leftColumn.getChildren().add(campName);
        VBox rightColumn = new VBox(5);
        Button submitName = new Button("Submit Name");
        rightColumn.getChildren().add(submitName);
        firstScreen.getChildren().addAll(leftColumn,rightColumn);
        return firstScreen;
    }

    public HBox onAddGuest(){
        String currentName ="";
        HBox firstScreen = new HBox(10);
        VBox leftColumn = new VBox(5);
        Spinner<Integer> guestID = new Spinner<>(1000,9999,1000,1);
        TextArea guestName = new TextArea();
        guestName.setPromptText("Enter guest name: ");
        leftColumn.getChildren().addAll(guestName,guestID);
        VBox rightColumn = new VBox(5);
        Button submitName = new Button("Submit Name");

        rightColumn.getChildren().add(submitName);
        firstScreen.getChildren().addAll(leftColumn,rightColumn);
        return firstScreen;
    }

   // public Guest createGuest(int indentifier,String name, String dateOfBirth, String email,int phoneNumber){
   //     Guest newGuest = new Guest();
   // }




}
