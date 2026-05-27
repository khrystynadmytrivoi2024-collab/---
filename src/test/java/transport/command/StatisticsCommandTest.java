package transport.command;

import transport.model.Train;
import transport.model.Wagon;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StatisticsCommandTest {
    @Mock
    private Train train;

    @Mock
    private Wagon wagon;

    @Test
    @DisplayName("Показ статистики")
    void testShowStatistics() {
        when(train.totalPassengers()).thenReturn(50);
        when(train.totalBaggage()).thenReturn(1800.0);
        when(train.averagePassengers()).thenReturn(25.0);
        when(train.getMostLoaded()).thenReturn(wagon);

        StatisticsCommand command = new StatisticsCommand(train);
        command.execute("");

        verify(train, times(1)).totalPassengers();
        verify(train, times(1)).totalBaggage();
        verify(train, times(1)).averagePassengers();
        verify(train, times(1)).getMostLoaded();
    }

    @Test
    @DisplayName("Перевірка опису команди")
    void testGetDescription() {
        StatisticsCommand command = new StatisticsCommand(train);
        assertNotNull(command.getDescription());
    }
}