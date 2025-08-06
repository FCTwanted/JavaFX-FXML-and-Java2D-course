module com.example.interfacesworkspaceut5 {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT1_Layouts;
    opens com.example.interfacesworkspaceut5.UT1_Layouts to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT2_Controls;
    opens com.example.interfacesworkspaceut5.UT2_Controls to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT3_Events;
    opens com.example.interfacesworkspaceut5.UT3_Events to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AA_Contador;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AA_Contador to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AB_Login;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AB_Login to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AC_Calculator;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AC_Calculator to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AD_Escenas;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AD_Escenas to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT4_FXML.AG_ColorPicker;
    opens com.example.interfacesworkspaceut5.UT4_FXML.AG_ColorPicker to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar;
    opens com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar to javafx.fxml;

    exports com.example.interfacesworkspaceut5.UT5_Java2D;
    opens com.example.interfacesworkspaceut5.UT5_Java2D to javafx.fxml;
}