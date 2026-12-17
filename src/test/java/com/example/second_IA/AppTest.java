package com.example.second_IA;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    private final App obj = new App();

    @Test
    public void testCircle() {
        assertEquals(78.5, obj.circle(5), 0.001);
    }

    @Test
    public void testSquare() {
        assertEquals(16.0, obj.square(4), 0.001);
    }
}

