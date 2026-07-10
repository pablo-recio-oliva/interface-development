module com.mycompany.tareafinaljavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.tareafinaljavafx to javafx.fxml;
    exports com.mycompany.tareafinaljavafx;
}
