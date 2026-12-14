module cl.duoc.proyecto_final {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;

    opens cl.duoc.proyecto_final to javafx.fxml;
    opens cl.duoc.proyecto_final.Controller to javafx.fxml;
    opens cl.duoc.proyecto_final.model to javafx.base;
    exports cl.duoc.proyecto_final;
}