package com.example.calculator;

import java.util.ArrayList;
import java.util.List;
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
    List<Integer> negatives = new ArrayList<>();
    int sum = 0;

    for (String part : parts) {
        if (part.isEmpty()) continue;
        int num = Integer.parseInt(part.trim());
        if (num < 0) negatives.add(num);
        sum += num;
    }

    if (!negatives.isEmpty()) {
        throw new IllegalArgumentException(
            "negative numbers not allowed: " + negatives.toString().replaceAll("[\\[\\] ]", "")
        );
    }

    return sum;
}

}
