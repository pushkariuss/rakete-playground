package ru.pushkariuss.rakete.leetcode.others;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * You are given an integer numRows.
 * Return the first numRows of Pascal's triangle.
 * In Pascal's triangle, each number is the sum of the two numbers directly above it and
 * the first and last number on each row must be equal to 1.
 * <p>
 * Example 1:
 * Input: numRows = 5
 * Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 * <p>
 * Example 2:
 * Input: numRows = 1
 * Output: [[1]]
 * <p>
 * Constraints: 1 <= numRows <= 30
 */
public class PascalsTriangle {
    public List<List<Integer>> generate(int numRows) {
        if (numRows <= 0 || numRows > 30)
            throw new IllegalArgumentException("numRows must be greater than 0 and less than or equals to 30");

        final List<List<Integer>> list = new ArrayList<>(numRows);
        Integer[] prev = null;
        for (int rowIdx = 0; rowIdx < numRows; rowIdx++) {
            Integer[] cur = createRow(rowIdx, prev);
            list.add(Arrays.asList(cur));
            prev = cur;
        }
        return list;
    }

    private static Integer[] createRow(int rowIdx, Integer[] prev) {
        Integer[] row = new Integer[rowIdx + 1];
        row[0] = 1;
        row[rowIdx] = 1;
        if (prev != null) {
            for (int j = 1; j <= rowIdx / 2; j++) {
                final int sum = prev[j - 1] + prev[j];
                row[j] = sum;
                row[rowIdx - j] = sum;
            }
        }
        return row;
    }
}
