module pe.edu.upeu {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires static lombok;
    requires org.kordamp.bootstrapfx.core;

    // Esto permite que JavaFX lea tus archivos FXML
    opens pe.edu.upeu.controller to javafx.fxml;

    // ESTO ES CLAVE: Permite que la Tabla lea los datos de tu modelo Ciudadano
    opens pe.edu.upeu.model to javafx.base;

    exports pe.edu.upeu;
}