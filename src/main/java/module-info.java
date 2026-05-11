module pe.edu.upeu {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires static lombok;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;


    opens pe.edu.upeu.controller to javafx.fxml;


    opens pe.edu.upeu.model to javafx.base;

    exports pe.edu.upeu;
}