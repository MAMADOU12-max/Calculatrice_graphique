module csi.calculatrice_graphique {
    requires javafx.controls;
    requires javafx.fxml;


    opens csi.calculatrice_graphique to javafx.fxml;
    exports csi.calculatrice_graphique;
}