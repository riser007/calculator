package com.example.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class StringCalculatorTest {

	private final StringCalculator calculator = new StringCalculator();

    @Test
    void emptyStringShouldReturnZero() {
        assertEquals(0, calculator.add(""));
	}

}
