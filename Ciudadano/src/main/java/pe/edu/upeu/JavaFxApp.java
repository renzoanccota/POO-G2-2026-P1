package pe.edu.upeu;

import io.micronaut.context.ApplicationContext;
import io.micronaut.runtime.Micronaut;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JavaFxApp extends javafx.application.Application {
    private ApplicationContext ctx;
    private Parent parent;


    @Override
    public void init() throws Exception {
        ctx= Micronaut.build(getParameters().getRaw().toArray(new String[0]))
                .mainClass(JavaFxApp.class)
                        .start();
        FXMLLoader fxmlLoader=new FXMLLoader(getClass().getResource("/view/maingui.fxml"));
        fxmlLoader.setControllerFactory(ctx::getBean);
        parent=fxmlLoader.load();
    }

    @Override
    public void start(Stage stage) throws Exception {
    Scene scene=new Scene(parent);
    stage.setScene(scene);
    stage.setTitle("Padron ciudadano");
    stage.setResizable(true);
    stage.show();
    }

    @Override
    public void stop() throws Exception {
        if(ctx!=null){ ctx.close();}
        super.stop();
    }
}
