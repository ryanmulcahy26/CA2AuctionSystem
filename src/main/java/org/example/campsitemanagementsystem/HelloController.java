
package org.example.campsitemanagementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;


public class HelloController {

    private ManagementSystem manager = new ManagementSystem();

    private LinkedList<VBox> screens;

    private LinkedList<ScrollPane> menuOptions;

    @FXML
    private TextField addCampsiteName;
    @FXML
    private TextField addContactInfo;
    @FXML
    private TextField addCampsiteLocation;
    @FXML
    private ComboBox<Integer> starsBoxChoice;
    @FXML
    private Label addCampsiteError;
    @FXML
    private VBox addCampingAreaScreen;
    @FXML
    private VBox addBookingScreen2;
    @FXML
    private VBox viewPlotsScreen;
    @FXML
    private VBox addFacilityScreen;
    @FXML
    private VBox addPlotScreen;
    @FXML
    private VBox addCampsiteScreen;
    @FXML
    private VBox cancelBookingsScreen;
    @FXML
    private VBox viewFacilitiesScreen;

    @FXML
    private VBox viewAreasScreen;

    @FXML
    private VBox viewBookingsScreen;

    @FXML
    private ScrollPane campsiteOptions;

    @FXML
    private VBox campsiteMenuScreen;

    @FXML
    private ScrollPane mainMenuOptions;
    @FXML
    private VBox addBookingNoGuests;
    @FXML
    private VBox viewCampsitesScreen;
    @FXML
    private VBox ViewGuestsScreen;

    @FXML
    private VBox mainMenuScreen;

    @FXML
    private VBox addGuestScreen;

    @FXML
    private Label welcomeText;

    @FXML
    private VBox addBookingsScreen1;

    @FXML
    public void initialize() {
        manager.addTestLists();
        screens = new LinkedList<>();
        menuOptions = new LinkedList<>();
        starsCombo();
        addScreens();
        addMenu();
        showMenu(mainMenuOptions);
        showScreen(mainMenuScreen);
    }

    private void addScreens() {
        screens.add(mainMenuScreen);
        screens.add(addGuestScreen);
        screens.add(ViewGuestsScreen);
        screens.add(viewBookingsScreen);
        screens.add(campsiteMenuScreen);
        screens.add(viewCampsitesScreen);
        screens.add(viewAreasScreen);
        screens.add(viewPlotsScreen);
        screens.add(viewFacilitiesScreen);
        screens.add(addCampsiteScreen);
        screens.add(addBookingNoGuests);
        screens.add(addBookingsScreen1);
        screens.add(addBookingScreen2);
        screens.add(cancelBookingsScreen);
        screens.add(addPlotScreen);
        screens.add(addCampingAreaScreen);
        screens.add(addFacilityScreen);

    }

    private void starsCombo(){
        starsBoxChoice.getItems().addAll(0,1,2,3,4,5);
    }

    private void showScreen(VBox selectedScreen) {
        for (int i = 0; i < screens.getSize(); i++) {
            screens.get(i).setVisible(false);
            screens.get(i).setManaged(false);
        }

        selectedScreen.setVisible(true);
        selectedScreen.setManaged(true);
    }

    private void showMenu(ScrollPane selectedMenu){
        for(int i=0;i<menuOptions.getSize();i++){
            menuOptions.get(i).setVisible(false);
            menuOptions.get(i).setManaged(false);
        }

        selectedMenu.setVisible(true);
        selectedMenu.setManaged(true);
    }

    private void addMenu(){
        menuOptions.add(mainMenuOptions);
        menuOptions.add(campsiteOptions);
    }

    @FXML
    private void showAddPlot(){
        showScreen(addPlotScreen);
    }

    @FXML
    private void showAddGuest() {
        showScreen(addGuestScreen);
    }



    @FXML
    private void showViewGuests(){
        showScreen(ViewGuestsScreen);
    }

    @FXML
    private void ShowMainMenuScreen(){
        showScreen(mainMenuScreen);
        showMenu(mainMenuOptions );
    }

    @FXML
    private void showCancelBooking(){
        showScreen(cancelBookingsScreen);
    }

    @FXML
    private void showAddCampsite(){
        showScreen(addCampsiteScreen);
    }

    @FXML
    private void showAddCampingArea(){
        showScreen(addCampingAreaScreen);
    }

    @FXML
    private void returnToMainMenu(){
        showScreen(mainMenuScreen);
        showMenu(mainMenuOptions);
    }



    @FXML
    private void showViewBookings(){
        showScreen(viewBookingsScreen);
    }


    @FXML
    private void noGuestAddGuest(){
        showScreen(addGuestScreen);
    }

    @FXML
    private void showViewCampsites(){
        showScreen(viewCampsitesScreen);
    }

    @FXML
    private void showAddBooking(){
        if(manager.checkGuestSize()==0){
            showScreen(addBookingNoGuests);
        }
        else{
            showScreen(addBookingsScreen1);
        }

    }

    @FXML
    private void showAddFacility(){
        showScreen(addFacilityScreen);
    }



    @FXML
    private void createNewCampsite(){
        String errorText="";
        if((addCampsiteName.getText().isEmpty()) || (addCampsiteLocation.getText().isEmpty()) || (starsBoxChoice.getValue()==null) || (addContactInfo.getText().isEmpty())){
            errorText += "All fields must be completed";

        }
        if(!addContactInfo.getText().matches("[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.com")){
            errorText += " Email must be in format (*****@****.com)";

        }

         if (errorText.isEmpty()){
            String campName = addCampsiteName.getText();
            String campLocation = addCampsiteLocation.getText();
            Integer starRating = starsBoxChoice.getValue();
            String contactInfo = addContactInfo.getText();
            System.out.println(campName);
            System.out.println(campLocation);
            System.out.println(starRating);
            System.out.println(contactInfo);
            manager.addCampsite(campName,campLocation,starRating,contactInfo);


        }
        addCampsiteError.setText(errorText);
    }

    @FXML
    private void showCampsiteMenu(){
        showScreen(campsiteMenuScreen);
        showMenu(campsiteOptions );
    }

    @FXML
    private void showAreas(){
        showScreen(viewAreasScreen);
    }
    @FXML
    private void submitBookingScreen1(){
        showScreen(addBookingScreen2);
    }

    @FXML
    private void showViewPlots(){
        showScreen(viewPlotsScreen);
    }
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Well");
    }

    @FXML
    private void showViewFacilities(){
        showScreen(viewFacilitiesScreen);
    }
}

