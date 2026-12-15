module com.serviciotecnicopcs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.serviciotecnicopcs to javafx.fxml, javafx.base;
    opens com.serviciotecnicopcs.controlador to javafx.fxml;
    opens com.serviciotecnicopcs.modelo to javafx.base, javafx.fxml;

    exports com.serviciotecnicopcs;
    exports com.serviciotecnicopcs.modelo;
}
