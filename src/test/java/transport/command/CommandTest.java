package transport.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {

    @Test
    @DisplayName("Тест базової імплементації Command")
    void testCommandInterface() {
        Command command = new Command() {
            @Override
            public String getDescription() {
                return "Test Command Description";
            }

            @Override
            public void execute(String args) {
                // Пуста реалізація для тесту
            }
        };

        assertNotNull(command);
        assertEquals("Test Command Description", command.getDescription());
        assertDoesNotThrow(() -> command.execute("test"));
    }
}