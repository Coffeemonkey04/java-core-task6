package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void shouldGreetWithProvidedName() {
        assertEquals("Привет, Анастасия!", App.greet("Анастасия"));
    }

    @Test
    void shouldGreetWithEmptyName() {
        assertEquals("Привет, !", App.greet(""));
    }

    @Test
    void shouldGreetGuestWhenNameIsNull() {
        assertEquals("Привет, гость!", App.greet(null));
    }
}