module org.example.auctionsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.auctionsystem to javafx.fxml;
    exports org.example.auctionsystem;
}