package ru.pushkariuss.rakete.leetcode;

import org.junit.jupiter.params.converter.SimpleArgumentConverter;

import java.util.Arrays;

public class IntArrayConverter extends SimpleArgumentConverter {
    @Override
    protected int[] convert(Object source, Class<?> targetType) {
        final String str = source != null ? source.toString().trim() : "";
        if (str.isEmpty()) return new int[0];

        return Arrays.stream(str.split(",", -1))
                .map(String::trim)
                .mapToInt(Integer::valueOf)
                .toArray();
    }
}
