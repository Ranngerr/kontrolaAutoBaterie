module cz.cernysps.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.cernysps.kontrolaautobaterie to javafx.fxml;
    exports cz.cernysps.kontrolaautobaterie;
}