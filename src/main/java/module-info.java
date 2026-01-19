module org.nika.nikasalade {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.nika.nikasalade to javafx.fxml;
    exports org.nika.nikasalade;
}