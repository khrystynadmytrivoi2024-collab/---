package transport.ui;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AppInitializationTest {

    @Test
    @DisplayName("Покриття ініціалізації головних класів (Launcher та MainApp)")
    void testConstructors() {

        // Тестує Launcher
        Launcher launcher = new Launcher();
        assertNotNull(launcher);

        // Тестує MainApp
        MainApp app = new MainApp();
        assertNotNull(app);
    }
}