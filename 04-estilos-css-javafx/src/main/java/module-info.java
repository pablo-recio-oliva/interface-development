module com.mycompany.ut7.t5.css.pablo.recio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.ut7.t5.css.pablo.recio to javafx.fxml;
    exports com.mycompany.ut7.t5.css.pablo.recio;
}
