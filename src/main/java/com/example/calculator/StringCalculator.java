package com.example.calculator;

import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String numbers) {
    if (numbers.isEmpty()) return 0;

    String delimiter = "[,\n]";
    if (numbers.startsWith("//")) {
        int delimiterIndex = numbers.indexOf("\n");
        delimiter = Pattern.quote(numbers.substring(2, delimiterIndex));
        numbers = numbers.substring(delimiterIndex + 1);
    }

    String[] parts = numbers.split(delimiter);
    int sum = 0;
    for (String part : parts) {
        if (!part.isEmpty())
            sum += Integer.parseInt(part);
    }
    return sum;
}

}
