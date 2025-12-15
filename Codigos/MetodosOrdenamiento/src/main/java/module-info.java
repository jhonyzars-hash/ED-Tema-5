module com.jhonysiystem.metodosordenamiento {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.jhonysiystem.metodosordenamiento to javafx.fxml;
    exports com.jhonysiystem.metodosordenamiento;
    exports com.jhonysiystem.metodosordenamiento.controller;
    opens com.jhonysiystem.metodosordenamiento.controller to javafx.fxml;
}