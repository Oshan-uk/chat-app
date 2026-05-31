module org.example.chatapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires javafx.base;


    opens org.example.chatapp to javafx.fxml;
    exports org.example.chatapp;
}