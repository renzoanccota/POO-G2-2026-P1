package pe.edu.upeu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;
import pe.edu.upeu.config.ConexionSQLite;

public class App extends Application {

    public static void main(String[] args) {
        ConexionSQLite con=new ConexionSQLite();
        con.conectar();
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass()
                .getResource("/view/maingui.fxml"));
        Scene scene = new Scene(loader.load(), 400, 600);
        scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Gestión de Ciudadanos");
        primaryStage.show();
    }
}
