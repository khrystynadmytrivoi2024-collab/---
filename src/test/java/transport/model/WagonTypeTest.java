package transport.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class WagonTypeTest {

    @Test
    @DisplayName("Перевірка значень enum WagonType")
    void testWagonTypeValues() {
        WagonType[] types = WagonType.values();
        assertEquals(4, types.length);
    }
}