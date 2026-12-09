package es.marta.gymfit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.nio.file.*;

public class GymFitApp extends Application {
    @Override public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("principal.fxml"));
        Parent root = loader.load();
        ClubController controller = loader.getController();
        Path datos = Paths.get(getParameters().getNamed().getOrDefault("data", "datos/socios.xml"));
        controller.abrir(new Repositorio(datos));
        Scene scene = new Scene(root, 1280, 840);
        scene.addEventFilter(javafx.scene.input.KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == javafx.scene.input.KeyCode.F1) {
                String tema = controller.temaDeAyuda(scene.getFocusOwner());
                getHostServices().showDocument("https://mgg06.github.io/di-helpndoc-mgg06/" + tema + ".html");
                event.consume();
            }
        });
        stage.setTitle("GymFit Club | Recepción"); stage.setScene(scene);
        stage.setMinWidth(1200); stage.setMinHeight(820);
        stage.setOnCloseRequest(e -> { if (!controller.permitirSalir()) e.consume(); });
        stage.show();
    }
}
