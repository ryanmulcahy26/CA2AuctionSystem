
package org.example.auctionsystem;

import javafx.fxml.FXML;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class HelloController {

    private ManagementSystem manager = new ManagementSystem();

    private LinkedList<VBox> screens;
    private LinkedList<ScrollPane> menuOptions;

    // Screens
    @FXML
    private VBox mainMenuScreen;

    @FXML
    private VBox bidderLoginScreen;
    @FXML
    private VBox viewMyListings;
    @FXML
    private VBox adminLoginScreen;

    @FXML
    private VBox createBidderScreen;
    @FXML
    private VBox createBidScreen;

    @FXML
    private VBox removeBidAdminScreen;

    @FXML
    private VBox viewAuctionLotsScreen;

    @FXML
    private VBox viewBiddingHistoryAdminScreen;

    @FXML
    private VBox viewCurrentAuctionsScreen;

    @FXML
    private VBox viewUsersScreen;

    @FXML
    private VBox userInfoScreen;

    @FXML
    private VBox viewBiddingHistoryUserScreen;

    @FXML
    private VBox removeBidUserScreen;

    @FXML
    private VBox makeListingScreen;

    // Lot search
    @FXML private VBox searchLotsScreen;
    @FXML private TextField searchNameField;
    @FXML private TextField searchTypeField;
    @FXML private TextField searchYearField;
    @FXML private TextField searchDescField;
    @FXML private ComboBox<String> lotSortBox;
    @FXML private Label searchLotsError;
    @FXML private TableView<AuctionLot> lotResultsTable;
    @FXML private TableColumn<AuctionLot, String> lotNameCol;
    @FXML private TableColumn<AuctionLot, String> lotTypeCol;
    @FXML private TableColumn<AuctionLot, Integer> lotYearCol;
    @FXML private TableColumn<AuctionLot, Double> lotPriceCol;
    @FXML private Label lotDetailsLabel;

    // Bidder search
    @FXML private VBox searchBiddersScreen;
    @FXML private TextField bidderNameField;
    @FXML private TextField bidderAddressField;
    @FXML private ComboBox<String> bidderSortBox;
    @FXML private TableView<Bidder> bidderResultsTable;
    @FXML private TableColumn<Bidder, String> bidderNameCol;
    @FXML private TableColumn<Bidder, String> bidderAddressCol;
    @FXML private Label bidderDetailsLabel;

    // Side menus
    @FXML
    private ScrollPane mainMenuOptions;

    @FXML
    private ScrollPane adminOptions;

    @FXML
    public void initialize() {

        screens = new LinkedList<>();
        menuOptions = new LinkedList<>();

        addScreens();
        addMenu();
        setupLotSearch();
        setupBidderSearch();
        addSampleData();

        showMenu(mainMenuOptions);
        showScreen(mainMenuScreen);
    }

    private void addScreens() {
        screens.add(searchLotsScreen);
        screens.add(searchBiddersScreen);
        screens.add(viewMyListings);
        screens.add(mainMenuScreen);
        screens.add(bidderLoginScreen);
        screens.add(adminLoginScreen);
        screens.add(createBidderScreen);
        screens.add(createBidScreen);
        screens.add(removeBidAdminScreen);
        screens.add(viewAuctionLotsScreen);
        screens.add(viewBiddingHistoryAdminScreen);
        screens.add(viewCurrentAuctionsScreen);
        screens.add(viewUsersScreen);
        screens.add(userInfoScreen);
        screens.add(viewBiddingHistoryUserScreen);
        screens.add(removeBidUserScreen);
        screens.add(makeListingScreen);
    }

    private void addMenu() {

        menuOptions.add(mainMenuOptions);
        menuOptions.add(adminOptions);
    }

    private void showScreen(VBox selectedScreen) {

        for (int i = 0; i < screens.getSize(); i++) {

            screens.get(i).setVisible(false);
            screens.get(i).setManaged(false);
        }

        selectedScreen.setVisible(true);
        selectedScreen.setManaged(true);
    }

    private void showMenu(ScrollPane selectedMenu) {

        for (int i = 0; i < menuOptions.getSize(); i++) {

            menuOptions.get(i).setVisible(false);
            menuOptions.get(i).setManaged(false);
        }

        selectedMenu.setVisible(true);
        selectedMenu.setManaged(true);
    }

    @FXML
    private void ShowMainMenuScreen() {
        showScreen(mainMenuScreen);
    }



    @FXML
    private void showBidderLogin() {
        showScreen(bidderLoginScreen);
    }

    @FXML
    private void showAdminLogin() {
        showScreen(adminLoginScreen);
    }

    @FXML
    private void showCreateBidder() {
        showScreen(createBidderScreen);
    }

    @FXML
    private void showCreateBid() {
        showScreen(createBidScreen);
    }

    @FXML
    private void showRemoveBidAdmin() {
        showScreen(removeBidAdminScreen);
    }

    @FXML
    private void viewInfoButton(){
        showScreen(userInfoScreen);
    }

    @FXML
    private void showViewAuctionLots() {
        showScreen(viewAuctionLotsScreen);
    }
    @FXML
    private void showMyListings(){
        showScreen(viewMyListings);
    }

    @FXML
    private void showViewBiddingHistoryAdmin() {
        showScreen(viewBiddingHistoryAdminScreen);
    }

    @FXML
    private void showViewCurrentAuctions() {
        showScreen(viewCurrentAuctionsScreen);
    }

    @FXML
    private void showViewUsers() {
        showScreen(viewUsersScreen);
    }

    @FXML
    private void showUserInfo() {
        showScreen(userInfoScreen);
    }

    @FXML
    private void showViewBiddingHistoryUser() {
        showScreen(viewBiddingHistoryUserScreen);
    }

    @FXML
    private void showRemoveBidUser() {
        showScreen(removeBidUserScreen);
    }

    @FXML
    private void showMakeListing() {
        showScreen(makeListingScreen);
    }

    @FXML
    private void returnToMainMenu() {
        showMenu(mainMenuOptions);
        showScreen(mainMenuScreen);
    }

    // Compatibility with existing FXML actions
    // Remove these after updating the FXML

    @FXML
    private void showAddCampsite() {
        showViewAuctionLots();
    }

    @FXML
    private void showAddGuest() {
        showViewBiddingHistoryUser();
    }

    @FXML
    private void showAddCampingArea() {
        showViewAuctionLots();
    }

    @FXML
    private void showAddPlot() {
        showViewBiddingHistoryAdmin();
    }

    @FXML
    private void showViewCampsites() {
        showViewUsers();
    }

    @FXML
    private void showAreas() {
        showViewCurrentAuctions();
    }

    @FXML
    private void showViewPlots() {
        showRemoveBidAdmin();
    }

    @FXML
    private void showAddFacility() {
        showCreateBid();
    }

    @FXML
    private void showViewFacilities() {
        showViewBiddingHistoryAdmin();
    }

    // sets up lot search screen when app opens
    private void setupLotSearch(){
        lotSortBox.getItems().addAll("Name (A-Z)", "Type (A-Z)",
                "Year (oldest first)", "Year (newest first)",
                "Price (low to high)", "Price (high to low)");
        lotSortBox.setValue("Name (A-Z)");
        // which value each column shows
        lotNameCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getName()));
        lotTypeCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getType()));
        lotYearCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getYearOfOrigin()));
        lotPriceCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getAskingPrice()));
        //stop javafx sorting, using the merge sort we wrote
        lotNameCol.setSortable(false);
        lotTypeCol.setSortable(false);
        lotYearCol.setSortable(false);
        lotPriceCol.setSortable(false);

        lotResultsTable.setOnMouseClicked(event -> showSelectedLot());
    }

    @FXML
    private void showSearchLots(){
        showScreen(searchLotsScreen);
    }

    @FXML
    private void searchLots(){
        //clear last search
        searchLotsError.setText("");
        lotDetailsLabel.setText("");
        lotResultsTable.getItems().clear();
        // change year into a number
        Integer year = null;
        String yearText = searchYearField.getText().trim();
        if (!yearText.isEmpty()){
            try{
                year = Integer.parseInt(yearText);
            }catch (NumberFormatException e){
                searchLotsError.setText("The year must be a whole number");
                return;
            }
        }
        // search
        LinkedList<AuctionLot> results = Searching.searchLots(
                manager.getAuctionLots().getAll(),
                searchNameField.getText(),
                searchTypeField.getText(),
                year,
                searchDescField.getText());
        // sort
        String order = lotSortBox.getValue();
        if (order.equals("Type (A-Z)")){
            Sorting.mergeSort(results, (a, b) -> a.getType().compareToIgnoreCase(b.getType()));
        } else if (order.equals("Year (oldest first)")){
            Sorting.mergeSort(results, (a, b) -> a.getYearOfOrigin().compareTo(b.getYearOfOrigin()));
        } else if (order.equals("Year (newest first)")){
            Sorting.mergeSort(results, (a, b) -> b.getYearOfOrigin().compareTo(a.getYearOfOrigin()));
        } else if (order.equals("Price (low to high)")){
            Sorting.mergeSort(results, (a, b) -> a.getAskingPrice().compareTo(b.getAskingPrice()));
        } else if (order.equals("Price (high to low)")){
            Sorting.mergeSort(results, (a, b) -> b.getAskingPrice().compareTo(a.getAskingPrice()));
        } else {
            Sorting.mergeSort(results, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        }
        // fill table with results
        Node<AuctionLot> current = results.getHead();
        while (current != null) {
            lotResultsTable.getItems().add(current.getData());
            current = current.getNext();
        }
        if (results.getHead() == null) {
            searchLotsError.setText("No lots found");
        }
    }
    // show details of the lot that user clicks
    private void showSelectedLot(){
        AuctionLot selected = lotResultsTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        //hash lookup using ID
        AuctionLot lot = manager.getAuctionLots().get(selected.getIdentifier());
        lotDetailsLabel.setText(lot.getName() + "\n" + lot.getDescription()
                + "\nAsking price: " + lot.getAskingPrice()
                + "\nSold: " + (lot.isSold() ? "Yes, for " + lot.getFinalPrice() : "No"));
    }

    // sets up the bidder search screen when the app opens
    private void setupBidderSearch(){
        bidderSortBox.getItems().addAll("Name (A-Z)", "Name (Z-A)", "Address (A-Z)");
        bidderSortBox.setValue("Name (A-Z)");

        bidderNameCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getName()));
        bidderAddressCol.setCellValueFactory(cell -> new ReadOnlyStringWrapper(cell.getValue().getAddress()));

        bidderNameCol.setSortable(false);
        bidderAddressCol.setSortable(false);

        bidderResultsTable.setOnMouseClicked(event -> showSelectedBidder());
    }

    @FXML
    private void showSearchBidders(){
        showScreen(searchBiddersScreen);
    }

    @FXML
    private void searchBidders(){
        //clear last search
        bidderDetailsLabel.setText("");
        bidderResultsTable.getItems().clear();
        //search
        LinkedList<Bidder> results = Searching.searchBidders(
                manager.getBidders().getAll(),
                bidderNameField.getText(),
                bidderAddressField.getText());
        //sort
        String order = bidderSortBox.getValue();
        if(order.equals("Name (Z-A)")){
            Sorting.mergeSort(results, (a, b) -> b.getName().compareToIgnoreCase(a.getName()));
        } else if(order.equals("Address (A-Z)")) {
            Sorting.mergeSort(results, (a, b) -> a.getAddress().compareToIgnoreCase(b.getAddress()));
        } else{
            Sorting.mergeSort(results, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        }
        // fill table with results
        Node<Bidder> current = results.getHead();
        while (current != null){
            bidderResultsTable.getItems().add(current.getData());
            current = current.getNext();
        }

        if (results.getHead() == null){
            bidderDetailsLabel.setText("No bidders found");
        }
    }

    //show details of the bidder the user clicks
    private void showSelectedBidder(){
        Bidder selected = bidderResultsTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        // hash lookup by bidder ID
        Bidder bidder = manager.getBidders().get(selected.getIdentifier());
        bidderDetailsLabel.setText(bidder.getName() + "\n" + bidder.getAddress()
                + "\n" + bidder.getEmail() + "\n" + bidder.getPhoneNumber());
    }

    // TEMPORARY: delete when lots and bidders can be added in the app
    private void addSampleData() {
        manager.addAuctionLot(1000, "Oak Chair", "Waterford", 1890, "Furniture", 1.0, 150.0, "2026-12-30", null)
                .setDescription("Carved wooden dining chair");
        manager.addAuctionLot(1001, "Armchair", "Cork", 1750, "Furniture", 1.5, 400.0, "2026-12-30", null)
                .setDescription("Green velvet seat");
        manager.addAuctionLot(1002, "Blue Vase", "Dublin", 1900, "Ceramics", 0.3, 80.0, "2026-12-30", null)
                .setDescription("Hand painted vase");

        manager.addBidder(2000, "Mary Byrne", "Waterford", "01/01/1990", "mary@example.com", "0850000001", "test");
        manager.addBidder(2001, "Alan Power", "Cork", "01/01/1985", "alan@example.com", "0850000002", "test");
    }

}
