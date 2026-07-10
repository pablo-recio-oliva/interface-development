module com.mycompany.ut7.t6.ventanas.pablo.recio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.ut7.t6.ventanas.pablo.recio to javafx.fxml;
    exports com.mycompany.ut7.t6.ventanas.pablo.recio;
}
