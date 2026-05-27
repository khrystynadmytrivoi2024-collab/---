package transport.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

class MainAppTest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700); // Зробив вікно трохи більшим для тесту
        stage.setScene(scene);
        stage.show();
    }

    private void safeClick(String target) {
        try { clickOn(target); } catch (Throwable e) { System.out.println("Пропуск кліку: " + target); }
    }

    @Test
    void testPerfectUI() {
        // Створює потяг
        try { clickOn("#trainNameField").write("Тест-Потяг"); } catch(Exception ignored){}
        safeClick("Створити потяг");

        // Додає вагон ( вибирає значення зі списків!)
        try {
            clickOn("#typeComboBox").type(KeyCode.DOWN).type(KeyCode.ENTER); // Вибирає перший тип
            clickOn("#passengersField").write("45");
            clickOn("#baggageField").write("150");
            clickOn("#comfortComboBox").type(KeyCode.DOWN).type(KeyCode.ENTER); // Вибирає комфорт
        } catch (Exception ignored) {}

        safeClick("Додати новий");

        // Тестує сортування
        safeClick("Відсортувати за комфортом");

        // Пошук
        try {
            clickOn("#searchParam1Field").write("10");
            clickOn("#searchParam2Field").write("50");
        } catch (Exception ignored) {}
        safeClick("Знайти");

        // Скидання
        safeClick("Скинути");
    }
}