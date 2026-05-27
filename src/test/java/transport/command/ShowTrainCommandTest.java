package transport.command;

import transport.model.Train;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ShowTrainCommandTest {
    @Mock
    private Train train;

    @Test
    @DisplayName("Показ потяга")
    void testShowTrain() {
        ShowTrainCommand command = new ShowTrainCommand(train);
        command.execute("");
        assertNotNull(command); // Просто перевіряємо, що команда виконується
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        ShowTrainCommand command = new ShowTrainCommand(train);
        assertNotNull(command.getDescription());
    }
}