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

	@Test
	void singleNumberShouldReturnItself() {
		assertEquals(1, calculator.add("1"));
	}

	@Test
	void twoNumbersShouldReturnSum() {
		assertEquals(6, calculator.add("1,5"));
	}

	@Test
	void multipleNumbersShouldReturnSum() {
		assertEquals(10, calculator.add("1,2,3,4"));
	}

	@Test
	void newLinesBetweenNumbersShouldBeHandled() {
		assertEquals(6, calculator.add("1\n2,3"));
	}

	@Test
	void customDelimiterShouldBeHandled() {
		assertEquals(3, calculator.add("//;\n1;2"));
	}

	@Test
	void negativeNumbersShouldThrowException() {
		IllegalArgumentException ex = assertThrows(
			IllegalArgumentException.class,
			() -> calculator.add("1,-2,3,-4")
		);
		assertEquals("negative numbers not allowed: -2,-4", ex.getMessage());
	}




}
