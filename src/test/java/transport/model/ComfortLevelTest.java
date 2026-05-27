package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class ComfortLevelTest {

    @Test
    @DisplayName("Перевірка значень enum ComfortLevel")
    void testComfortLevelValues() {
        ComfortLevel[] levels = ComfortLevel.values();
        assertEquals(4, levels.length);
    }
}