
package org.example.campsitemanagementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;

public class HelloController {

    private ManagementSystem manager = new ManagementSystem();

    private LinkedList<VBox> screens;

    private LinkedList<ScrollPane> menuOptions;

    @FXML
    private Spinner<Integer> guestIDSpinner;
    @FXML
    private Spinner<Integer> bookingIdSpinner;
    @FXML
    private TextField guestNameField;
    @FXML
    private TextField dobField;
    @FXML
    private TextField guestEmailField;
    @FXML
    private TextField guestNumField;
    @FXML
    private Label addGuestError;
    @FXML
    private TableView<Bidder> viewGuestsTable;
    @FXML
    private TableColumn<Bidder,Integer> guestIDCol;
    @FXML
    private Label addFacilityError;
    @FXML
    private TableColumn<Bidder, String> guestNameCol;
    @FXML
    private TableColumn<Bidder, String> dobCol;
    @FXML
    private TableColumn<Bidder, String> emailCol;
    @FXML
    private TableColumn<Bidder, Integer> phoneNumCol;
    @FXML
    private TableView<Bid> bookingsTable;
    @FXML
    private TableColumn<Bid, Integer> bookingIDCol;
    @FXML
    private TableColumn<Bid, String> bookedGuestCol;
    @FXML
    private TableColumn<Bid, String> startDateCol;
    @FXML
    private TableColumn<Bid, String> endDateCol;
    @FXML
    private TableColumn<Bid, String> bookedSiteCol;
    @FXML
    private TableView<Facility> facilitiesTable;
    @FXML
    private TableColumn<Facility, String> facSiteCol;
    @FXML
    private TableColumn<Facility, String> facAreaCol;
    @FXML
    private TableColumn<Facility, String> facPlotCol;
    @FXML
    private TableColumn<Facility, String> facilityCol;
    @FXML
    private TableColumn<Bid, String> bookedAreaCol;
    @FXML
    private TableColumn<Bid, Integer> numGuestsCol;
    @FXML
    private TextField addCampsiteName;
    @FXML
    private TextField addContactInfo;
    @FXML
    private TextField addCampsiteLocation;
    @FXML
    private ComboBox<Integer> starsBoxChoice;
    @FXML
    private ComboBox<String> guestBoxChoice;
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
    private TextField startDateField;
    @FXML
    private ComboBox<String> hasPowerBox;
    @FXML
    private Label bookingError1;
    @FXML
    private TableView<CampingArea> areasTable;
    @FXML
    private TableColumn<CampingArea, Integer> areaIdCol;
    @FXML
    private TableColumn<CampingArea, String> areaDescCol;

    @FXML
    private TableColumn<CampingArea, Integer> areaPlotsCol;
    @FXML
    private VBox viewAreasScreen;
    @FXML
    private ComboBox<String> campsiteBoxChoice;
    @FXML
    private ComboBox<String> areaChoiceBox;
    @FXML
    private ComboBox<String> plotChoiceBox;
    @FXML
    private Label bookingError2;
    @FXML
    private TableView<AuctionLot> campsiteTable;
    @FXML
    private TableColumn<AuctionLot, String> siteNameCol;
    @FXML
    private TableColumn<AuctionLot, String> siteAddressCol;
    @FXML
    private ComboBox<String> areaToAddPlotBox;
    @FXML
    private TableColumn<AuctionLot, Integer> siteRatingCol;
    @FXML
    private TableColumn<AuctionLot, String> siteContactCol;
    @FXML
    private TableColumn<AuctionLot, Integer> siteAreasCol;
    @FXML
    private TableColumn<AuctionLot, Integer> sitePlotsCol;
    @FXML
    private VBox viewBookingsScreen;
    @FXML
    private Label cancelNoGuests;
    @FXML
    private ComboBox<String> cancelBookingBox;
    @FXML
    private ScrollPane campsiteOptions;
    @FXML
    private TextField facilityToAdd;
    @FXML
    private VBox campsiteMenuScreen;
    @FXML
    private Label AddAreaErrorText;
    @FXML
    private ScrollPane mainMenuOptions;
    @FXML
    private VBox addBookingNoGuests;
    @FXML
    private VBox viewCampsitesScreen;
    @FXML
    private VBox ViewGuestsScreen;
    @FXML
    private TextField plotTypeField;
    @FXML
    private VBox mainMenuScreen;
    @FXML
    private TextField endDateField;
    @FXML
    private Spinner<Integer> numGuestSpinner;
    @FXML
    private VBox addGuestScreen;
    @FXML
    private TableView<Plot> plotsTable;
    @FXML
    private Label addPlotErrorText;
    @FXML
    private TableColumn<Plot, Integer> plotIdCol;
    @FXML
    private TableColumn<Plot, String> plotTypeCol;
    @FXML
    private TableColumn<Plot, String> plotPowerCol;
    @FXML
    private TableColumn<Plot, Integer> plotRoomsCol;
    @FXML
    private TableColumn<Plot, Integer> plotBedsCol;
    @FXML
    private TableColumn<Plot, Double> plotSizeCol;
    @FXML
    private  TableColumn<Plot, Double> plotCostCol;
    @FXML
    private Label welcomeText;
    @FXML
    private ComboBox<String> areaAddToSiteBox;
    @FXML
    private Spinner<Integer> areaIdSpinner;
    @FXML
    private TextField areaDescField;
    @FXML
    private Label addAreaErrorText;
    @FXML
    private VBox addBookingsScreen1;
    @FXML
    private Spinner<Integer> plotIdSpinner;
    @FXML
    private Spinner<Integer> bedroomsSpinner;
    @FXML
    private Spinner<Integer> bedsSpinner;
    @FXML
    private Spinner<Double> plotSizeSpinner;
    @FXML
    private Spinner<Double> plotCostSpinner;

    @FXML
    public void initialize() {
        manager.addTestLists();
        guestIDSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1000, 9999, 1000
                )
        );
        bedroomsSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,10,1
                )
        );
        bedsSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,20,1
                )
        );
        plotSizeSpinner.setValueFactory(
                new SpinnerValueFactory.DoubleSpinnerValueFactory(
                        1,1000,1
                )
        );
        plotCostSpinner.setValueFactory(
                new SpinnerValueFactory.DoubleSpinnerValueFactory(
                        1,200,1
                )
        );
        plotIdSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1000,9999,1000
                )
        );
        bookingIdSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1000,9999,1000
                )
        );
        numGuestSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1,20,1
                )
        );
        areaIdSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1000,9999,1000
                )
        );
        screens = new LinkedList<>();
        menuOptions = new LinkedList<>();
        starsCombo();
        setupGuestsTable();
        setupPlotsTable();
        setupBookingsTable();
        setupFacilityTable();
        setupCampsiteTable();
        setupAreaTable();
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


    public void refreshTable(){
        ObservableList<Bidder> guestData= FXCollections.observableArrayList();

        LinkedList<Bidder> guests = manager.getGuests();

        for(int i=0;i< guests.getSize();i++){
            guestData.add(guests.get(i));
        }
        viewGuestsTable.setItems(guestData);
    }

    public void refreshFacTable(){
        ObservableList<Facility> facilityData = FXCollections.observableArrayList();

        LinkedList<Facility> facilities = manager.getAllFacilities();

        for(int i=0;i<facilities.getSize();i++){
            facilityData.add(facilities.get(i));
        }
        facilitiesTable.setItems(facilityData);
    }

    public void refreshAreaTable(){
        ObservableList<CampingArea> areaData = FXCollections.observableArrayList();
        LinkedList<CampingArea> areas = manager.getAllAreas();
        for(int i =0;i<areas.getSize();i++){
            areaData.add(areas.get(i));
        }
        areasTable.setItems(areaData);
    }
    public void refreshCampsiteTable(){
        ObservableList<AuctionLot> campsiteData = FXCollections.observableArrayList();
        LinkedList<AuctionLot> campsites = manager.getCampsites();
        for(int i=0;i<campsites.getSize();i++){
            campsiteData.add(campsites.get(i));
        }
        campsiteTable.setItems(campsiteData);
    }


    public void refreshPlotsTable(){
        ObservableList<Plot> plotsData = FXCollections.observableArrayList();
        LinkedList<Plot> plots = manager.getAllPlots();
        for(int i=0;i<plots.getSize();i++){
            plotsData.add(plots.get(i));
        }
        plotsTable.setItems(plotsData);
    }

    public void refreshBookingTable(){
        ObservableList<Bid> bookingData = FXCollections.observableArrayList();
        LinkedList<Bid> bookings = manager.getAllBookings();

        for(int i=0;i<bookings.getSize();i++){
            bookingData.add(bookings.get(i));
        }
        bookingsTable.setItems(bookingData);
    }

    public void populateGuestBox(){
        guestBoxChoice.getItems().clear();
        LinkedList<Bidder> options = manager.getGuests();
        for(int i=0;i<options.getSize();i++){
            Bidder current = options.get(i);
            String currentInfo = "Guest ID: "+current.getIdentifier()+" Name: "+current.getName();
            guestBoxChoice.getItems().add(currentInfo);
        }
    }

    public void populateHasPowerBox(){
        hasPowerBox.getItems().clear();
        hasPowerBox.getItems().add("Yes");
        hasPowerBox.getItems().add("No");
    }

    public void populateSiteBox(){
        campsiteBoxChoice.getItems().clear();
        LinkedList<AuctionLot> options = manager.getCampsites();
        for(int i=0;i<options.getSize();i++){
            AuctionLot current = options.get(i);
            String currentInfo = current.getName();
            campsiteBoxChoice.getItems().add(currentInfo);
        }
    }

    public void populatePlotToAreaBox(){
        areaToAddPlotBox.getItems().clear();
        LinkedList<String> areaAndSite = manager.listAreaWithSite();
        for(int i=0;i<areaAndSite.getSize();i++){
            String currentInfo = areaAndSite.get(i);
            areaToAddPlotBox.getItems().add(currentInfo);
        }
    }

    public void populateCancelBookingBox(){
        cancelBookingBox.getItems().clear();
        LinkedList<Bid> bookings = manager.getAllBookings();
        for(int i=0;i<bookings.getSize();i++){
            Bid current = bookings.get(i);
            String currentInfo = current.toString();
            cancelBookingBox.getItems().add(currentInfo);
        }
    }



    public AuctionLot convertSiteText(){
        String chosenSite = campsiteBoxChoice.getValue();
        LinkedList<AuctionLot> allSites = manager.getCampsites();
        for(int i=0;i<allSites.getSize();i++){
            AuctionLot currentSite = allSites.get(i);
            String currentName = currentSite.getName();
            if(currentName.equals(chosenSite)){
                return  currentSite;
            }
        }
        return null;
    }

    public void populatePlotBox(){
        plotChoiceBox.getItems().clear();
        CampingArea chosenArea = convertAreaText();
        LinkedList<Plot> options = chosenArea.getPlots();
        for(int i=0;i<options.getSize();i++){
            Plot current = options.get(i);
            String currentInfo = current.toString();
            plotChoiceBox.getItems().add(currentInfo);
        }
    }

    public void populateAreaToSiteBox(){
        areaAddToSiteBox.getItems().clear();
        LinkedList<AuctionLot> campsites = manager.getCampsites();
        for(int i=0;i<campsites.getSize();i++){
            String currentInfo = campsites.get(i).getName();
            areaAddToSiteBox.getItems().add(currentInfo);
        }
    }

    public CampingArea convertAreaText(){
        String chosenArea = areaChoiceBox.getValue();
        String idText = chosenArea.substring(4,8);
        Integer chosenId = Integer.parseInt(idText);
        LinkedList<CampingArea> allAreas = manager.getAllAreas();
        for(int i=0;i<allAreas.getSize();i++){
            CampingArea current = allAreas.get(i);
            Integer currentId = current.getIdentifier();
            if(currentId.equals(chosenId)){
                return current;
            }
        }
        return null;
    }

    public Plot convertPlotText(){
        String chosenPlot = plotChoiceBox.getValue();
        LinkedList<Plot> allPlots = manager.getAllPlots();
        for(int i=0;i<allPlots.getSize();i++){
            Plot currentPlot = allPlots.get(i);
            String currentInfo = currentPlot.toString();
            if(currentInfo.equals(chosenPlot)){
                return currentPlot;
            }
        }
        return null;
    }

    public void populateAreaBox(){
        areaChoiceBox.getItems().clear();
        AuctionLot chosenCampsite = convertSiteText();
        LinkedList<CampingArea> options = chosenCampsite.getCampingAreas();
        for(int i=0;i<options.getSize();i++){
            CampingArea current = options.get(i);
            String currentInfo = "ID: "+current.getIdentifier()+" Description: "+current.getDescription();
            areaChoiceBox.getItems().add(currentInfo);
        }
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

    private void setupBookingsTable(){
        bookingIDCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getIdentifier()));
        bookedGuestCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getBookedGuest()));
        startDateCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getStartDate()));
        endDateCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getEndDate()));
        bookedSiteCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getCampSite()));
        bookedAreaCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getCampingArea()) );
        numGuestsCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getNumGuests()));
    }

    private void setupAreaTable(){
        areaIdCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getIdentifier()));
        areaDescCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getDescription()));
        areaPlotsCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().countPlots()));
    }

    private  void setupFacilityTable(){
        facSiteCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getSiteInfo()));
        facAreaCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getAreaInfo()));
        facPlotCol.setCellValueFactory(cell-> new ReadOnlyStringWrapper(cell.getValue().getPlotInfo()));
        facilityCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getFacility()));
    }

    private  void setupCampsiteTable(){
        siteNameCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getName()));
        siteAddressCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getAddress()));
        siteRatingCol.setCellValueFactory(cell-> new ReadOnlyObjectWrapper<>(cell.getValue().getNumStars()));
        siteContactCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getContactInfo()));
        siteAreasCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().countAreas()));
        sitePlotsCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().countPlots()));
    }

    private void setupPlotsTable(){
        plotIdCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getIdentifier()));
        plotTypeCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getType()));
        plotPowerCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().powerYesOrNo()));
        plotRoomsCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getBedRooms()));
        plotBedsCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getBeds()));
        plotSizeCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getPlotSize()));
        plotCostCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getCostPerNight()));
    }

    private void setupGuestsTable(){
        guestIDCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getIdentifier()));
        guestNameCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getName()));
        dobCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getDateOfBirth()));
        emailCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getEmail()) );
        phoneNumCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getPhoneNumber()));
    }

    @FXML
    private void showAddPlot(){
        populateHasPowerBox();
        populatePlotToAreaBox();
        showScreen(addPlotScreen);
    }

    @FXML
    private void showAddGuest() {
        showScreen(addGuestScreen);
    }



    @FXML
    private void showViewGuests(){
        refreshTable();
        showScreen(ViewGuestsScreen);
    }

    @FXML
    private void ShowMainMenuScreen(){
        showScreen(mainMenuScreen);
        showMenu(mainMenuOptions );
    }

    @FXML
    private void showCancelBooking(){
        if(manager.getGuests().getSize()==0){
            cancelNoGuests.setText("There are no guests for a booking to be made under!");
            cancelNoGuests.setVisible(true);
        }
        if(manager.getAllBookings().getSize()==0){
            cancelNoGuests.setText("There are no Bookings to be cancelled!");
            cancelNoGuests.setVisible(true);
        }
        populateCancelBookingBox();
        showScreen(cancelBookingsScreen);
    }

    @FXML
    private void showAddCampsite(){
        showScreen(addCampsiteScreen);
    }

    @FXML
    private void showAddCampingArea(){
        populateAreaToSiteBox();
        showScreen(addCampingAreaScreen);
    }

    @FXML
    private void returnToMainMenu(){
        showScreen(mainMenuScreen);
        showMenu(mainMenuOptions);
    }



    @FXML
    private void showViewBookings(){
        refreshBookingTable();
        showScreen(viewBookingsScreen);
    }


    @FXML
    private void noGuestAddGuest(){
        showScreen(addGuestScreen);
    }

    @FXML
    private void showViewCampsites(){
        refreshCampsiteTable();
        showScreen(viewCampsitesScreen);
    }

    @FXML
    private void showAddBooking(){
        if(manager.checkGuestSize()==0){
            showScreen(addBookingNoGuests);
        }
        else{

            populateGuestBox();
            showScreen(addBookingsScreen1);
        }

    }

    @FXML
    private void showAddFacility(){
        populateSiteBox();
        showScreen(addFacilityScreen);
    }

    @FXML
    private void addFacilityToSite(){

    }

    @FXML
    private void createNewGuest(){
       String errorText="";
       int currentSpinnerVal = guestIDSpinner.getValue();
       if(manager.guestIDTaken(currentSpinnerVal)){
           errorText += "Guest ID Already Taken";
       }
       if((guestNameField.getText().isEmpty())|| (dobField.getText().isEmpty()) || (guestNameField.getText().isEmpty()) || (guestNumField.getText().isEmpty())){
           errorText += " All fields must be completed";
       }
       if(!guestEmailField.getText().matches("[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.com")){
           errorText += " Email must be in format (****@****.com)";
       }
        if (!guestNumField.getText().matches("\\d{10}")) {
            errorText += "Phone number must contain exactly 10 digits";
        }
       if(!dobField.getText().matches("\\d{2}/\\d{2}/\\d{4}")){
           errorText += "Date of birth must be in format (dd/mm/yyyy)";
       }
       if(errorText.isEmpty()){
           Integer newGuestID = guestIDSpinner.getValue();
           String newGuestName = guestNameField.getText();
           String newGuestDob = dobField.getText();
           String newGuestEmail = guestEmailField.getText();
           Integer newGuestNum = Integer.parseInt(guestNumField.getText());
           manager.addGuest(newGuestID,newGuestName ,newGuestDob,newGuestEmail,newGuestNum);
       }
       addGuestError.setText(errorText);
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
            manager.viewFullCampsite();

        }
        addCampsiteError.setText(errorText);
    }
    private Bidder convertedGuest;
    private Integer newBookingId;
    private String newStartDate;
    private String newEndDate;
    private Integer numGuests;
    @FXML
    public void submitBookingScreen1(){
        String errorText = "";
    Integer currentSpinnerVal = bookingIdSpinner.getValue();
        if(guestBoxChoice.getValue()==null || startDateField.getText().isEmpty() || endDateField.getText().isEmpty()  ){
            errorText+= "All fields must be completed";
        }
        if(manager.bookingIDTaken(currentSpinnerVal)){
            errorText+=" Booking Id already taken";
        }
        if (!startDateField.getText().matches("\\d{2}/\\d{2}/\\d{4}")) {
            errorText += " Start date must be in format dd/MM/yyyy.";
        }

        if (!endDateField.getText().matches("\\d{2}/\\d{2}/\\d{4}")) {
            errorText += " End date must be in format dd/MM/yyyy.";
        }


        if(errorText.isEmpty()) {

            convertedGuest= convertedGuestChoice();
             newBookingId = bookingIdSpinner.getValue();
             newStartDate = startDateField.getText();
             newEndDate = endDateField.getText();
             numGuests = numGuestSpinner.getValue();
            populateSiteBox();
            showScreen(addBookingScreen2);
        }
        bookingError1.setText(errorText);
    }

    public void submitSiteChoice(){
        AuctionLot chosenSite = convertSiteText();
        if(chosenSite==null){
            bookingError2.setText("You must select a campsite before submitting or picking your area and plot.");
        }
        if(chosenSite!=null){
            populateAreaBox();
        }

    }

    public Bid convertChosenBooking(){
        if(cancelBookingBox.getValue()==null){
            return null;
        }
        else{
            String chosenString = cancelBookingBox.getValue();
            LinkedList<Bid> bookings = manager.getAllBookings();
            for(int i=0;i<bookings.getSize();i++){
                Bid current = bookings.get(i);
                String currentInfo = current.toString();
                if(chosenString.equals(currentInfo)){
                    return current;
                }
            }
        }
        return null;
    }
    public void submitCancelBooking(){
        if(cancelBookingBox.getValue()==null){
            cancelNoGuests.setText("No booking has been selected to be cancelled");
            cancelNoGuests.setVisible(true);
        }
        else{
            Bid chosenBooking = convertChosenBooking();
            manager.cancelBooking(chosenBooking);
        }
    }



    public void submitAreaChoice(){
        AuctionLot chosenSite = convertSiteText();
        String errorText="";
        if(areaChoiceBox.getValue()==null){
            errorText+=" You must select a camping area before pressing submit and picking an area and plot.";
        }
        if(chosenSite==null && areaChoiceBox.getValue()!=null){
            errorText+="You must select and submit a campsite first.";
        }
        if(errorText.isEmpty()){
            populatePlotBox();
        }
        bookingError2.setText(errorText);
    }

    public  void createBooking(){
        AuctionLot chosenSite = convertSiteText();
        CampingArea chosenArea = convertAreaText();
        Plot chosenPlot = convertPlotText();
        String errorText ="";
        if(chosenSite==null){
            errorText+="You must select and submit both a Campsite and Area before selecting and submitting a plot.";
        }
        if(chosenArea==null){
            errorText+="You must select and submit an area before selecting or submitting a plot.";
        }
        if(chosenPlot==null){
            errorText+="You must select a plot before submitting.";
        }
        if(errorText.isEmpty()){
            Integer newIdentifier = bookingIdSpinner.getValue();
            String newStart = startDateField.getText();
            String newEnd = endDateField.getText();
            String newSite = campsiteBoxChoice.getValue();
            String newArea = areaChoiceBox.getValue();
            String newBookedGuest = guestBoxChoice.getValue();
            Bidder bookedGuest = convertedGuestChoice();
            Integer numGuests = numGuestSpinner.getValue();
            Bid newBooking = manager.addBooking(newIdentifier,newStart,newEnd,newSite,newArea,newBookedGuest,numGuests);
            bookedGuest.addBooking(newBooking);
            showScreen(mainMenuScreen);

        }
        bookingError2.setText(errorText);
    }


    public Bidder convertedGuestChoice(){

        String chosenGuest = guestBoxChoice.getValue();
        String idText = chosenGuest.substring(10,14);
        Integer chosenID = Integer.parseInt(idText);
        for(int i=0;i<manager.getGuests().getSize();i++){
            Bidder currentGuest = manager.getGuests().get(i);
            if(currentGuest.getIdentifier().equals(chosenID)){
                return currentGuest;
            }
        }
        return null;
    }

    @FXML
    private void showCampsiteMenu(){
        showScreen(campsiteMenuScreen);
        showMenu(campsiteOptions);
    }

    @FXML
    private void showAreas(){
        refreshAreaTable();
        showScreen(viewAreasScreen);
    }


    @FXML
    private void showViewPlots(){
        refreshPlotsTable();
        showScreen(viewPlotsScreen);
    }
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Well");
    }

    @FXML
    private void showViewFacilities(){
        refreshFacTable();
        showScreen(viewFacilitiesScreen);
    }

    @FXML
    private void submitAddFacility(){
        String errorText = "";
        if((campsiteBoxChoice.getValue()==null) || (areaChoiceBox.getValue()==null) || (plotChoiceBox.getValue()==null) || (facilityToAdd.getText().isEmpty())){
            errorText += "All fields must be completed!";
        }
        else{
            Facility newFacility = new Facility(campsiteBoxChoice.getValue(),areaChoiceBox.getValue(),plotChoiceBox.getValue(),facilityToAdd.getText());
            Plot chosenPlot = convertPlotText();
            chosenPlot.addFacility(newFacility);
            System.out.println(newFacility.getFacility());
        }
        addFacilityError.setText(errorText);
    }

    @FXML
    private void submitAddArea(){
        String errorText = "";
        if((areaAddToSiteBox.getValue()==null) || (areaIdSpinner.getValue()==null) || (areaDescField.getText().isEmpty())){
            errorText += "All fields must be completed!";
        }
        if(manager.areaIdTaken(areaIdSpinner.getValue())){
            errorText+= " Area Id already taken!";
        }
        if(errorText.isEmpty()){
            String chosenSite = areaAddToSiteBox.getValue();
            AuctionLot campsiteToAddArea = manager.campNameToObject(chosenSite);
            Integer newAreaId = areaIdSpinner.getValue();
            String newAreaDesc = areaDescField.getText();
            CampingArea newArea = new CampingArea(newAreaId,newAreaDesc);
            campsiteToAddArea.addCampingArea(newArea);
        }
        addAreaErrorText.setText(errorText);
    }

    @FXML
    private void submitAddPlot(){
        String errorText = "";
        if((areaToAddPlotBox.getValue()==null) || (plotIdSpinner.getValue()==null) || (plotTypeField.getText().isEmpty()) || (hasPowerBox.getValue()==null) || (bedroomsSpinner.getValue()==null) || (bedsSpinner.getValue()==null) || (plotSizeSpinner.getValue()==null) || plotCostSpinner.getValue()==null){
            errorText += "All fields must be completed";
        }
        if(manager.plotIdTaken(plotIdSpinner.getValue())){
            errorText += " Plot ID already taken!";
        }
        if(errorText.isEmpty()){
            CampingArea areaToAddTo = areaChoiceToObject();
            Integer newPlotId = plotIdSpinner.getValue();
            String newPlotType = plotTypeField.getText();
            boolean newPlotPower = convertHasPowerBox();
            Integer newPlotRooms = bedroomsSpinner.getValue();
            Integer newPlotBeds = bedsSpinner.getValue();
            Double newPlotSize = plotSizeSpinner.getValue();
            Double newPlotCost = plotCostSpinner.getValue();
            Plot newPlot = new Plot(newPlotId,newPlotType,newPlotPower,newPlotRooms,newPlotBeds,newPlotSize,newPlotCost);
            areaToAddTo.addPlots(newPlot);
        }
        addPlotErrorText.setText(errorText);
    }

    private boolean convertHasPowerBox(){
        if(hasPowerBox.getValue()=="Yes"){
            return true;
        }
        return false;
    }
    private CampingArea areaChoiceToObject() {
        String chosenInfo = areaToAddPlotBox.getValue();
        LinkedList<AuctionLot> campsites = manager.getCampsites();
        for (int i = 0; i < manager.getCampsites().getSize(); i++) {
            AuctionLot currentCampsite = campsites.get(i);
            LinkedList<CampingArea> currentAreas = currentCampsite.getCampingAreas();
            for(int p=0;p<currentCampsite.getCampingAreas().getSize();p++){
                CampingArea area = currentAreas.get(p);
                String areaInfo = "Campsite Name: " + currentCampsite.getName()
                        + " Area ID: " + area.getIdentifier();

                if (chosenInfo.equals(areaInfo)) {
                    return area;
                }
            }


        }

        return null;
    }

    @FXML
    private void resetGuestData(){
        manager.resetGuests();
    }

    @FXML
    private void resetCampData(){
        manager.restCampsites();
    }

    @FXML
    private void loadData(){
        manager.load();
    }

    @FXML
    private void saveData(){
        manager.save();
    }

    @FXML
    private void returnToCampMenu(){
        showScreen(campsiteMenuScreen);
    }

}

