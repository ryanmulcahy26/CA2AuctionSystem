
package org.example.auctionsystem;

import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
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

        showMenu(mainMenuOptions);
        showScreen(mainMenuScreen);
    }

    private void addScreens() {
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

    // Compatibility with existing FXML actions.
    // Remove these after updating the FXML.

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
}
