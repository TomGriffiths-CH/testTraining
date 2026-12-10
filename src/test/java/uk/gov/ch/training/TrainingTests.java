package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TrainingTests {
    @ParameterizedTest
    @CsvSource({
            "2017, 16, 4",
            "1582, 18, 4",
            "2999, 24, 3"
    })
    public void task1inRange(int year, int day, int month) {
        assertEquals(String.valueOf(year) + "/" + String.valueOf(month) + "/" + String.valueOf(day), task1.easterdate(year));
    }
    @ParameterizedTest
    @CsvSource({
            "3000, 26, 3",
            "1581, 11, 1"
    })
    public void task1outOfRange(int year, int day, int month) {
        assertThrows(IllegalArgumentException.class,

                () -> task1.easterdate(year));
    }
}
