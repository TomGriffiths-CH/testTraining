package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GreeterTests {
    private Greeter greeter = new Greeter();


    @Test
    public void greeterGreetsPersonByName() {
        assertEquals("hello, Ada!", greeter.greet("Ada"));

    }

    @Test
    public void greeterThrowsExceptionForNull() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(null));

    }

    @Test
    public void greeterThrowsExceptionForblank() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(" "));

    }


}
