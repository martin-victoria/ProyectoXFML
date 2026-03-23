module com.mycompany.proyectoxfml {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.proyectoxfml to javafx.fxml;
    exports com.mycompany.proyectoxfml;
}
