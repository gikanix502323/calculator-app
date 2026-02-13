package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void addTest() {
        Calculator c = new Calculator();
        assertEquals(5, c.add(2,3));
    }
}
