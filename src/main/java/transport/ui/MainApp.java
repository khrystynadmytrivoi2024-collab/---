package transport.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import transport.repository.DatabaseManager;

import java.net.URL;

public class MainApp extends Application {
    private static final Logger logger = LogManager.getLogger(MainApp.class);

    @Override
    public void start(Stage stage) throws Exception {
        logger.info("Запуск графічного інтерфейсу...");

        // Ініціалізуємо базу даних перед запуском вікна
        DatabaseManager.initializeDatabase();

        // Завантажуємо файл дизайну з папки resources
        URL fxmlLocation = getClass().getResource("/main.fxml");
        if (fxmlLocation == null) {
            logger.error("Файл main.fxml не знайдено у папці resources!");
            throw new IllegalStateException("Не знайдено файл інтерфейсу main.fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);

        stage.setTitle("Система управління складом залізничного транспорту");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}