module cl.duoc.proyecto_final {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens cl.duoc.proyecto_final to javafx.fxml;
    exports cl.duoc.proyecto_final;
}