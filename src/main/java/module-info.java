module com.example.demotchi {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // Autorise le chargement des vues FXML
    opens com.example.demotchi to javafx.fxml;

    // INDISPENSABLE : Autorise les TableView à lire vos classes Enseignant et UE
    opens com.example.demotchi.model to javafx.base;

    exports com.example.demotchi;
}