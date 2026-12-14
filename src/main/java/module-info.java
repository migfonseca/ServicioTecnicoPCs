module com.serviciotecnico {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.serviciotecnico to javafx.fxml;
    opens com.serviciotecnico.controlador to javafx.fxml;
    opens com.serviciotecnico.modelo to javafx.base;
    exports com.serviciotecnico;
}
