package ru.pushkariuss.rakete.leetcode.others;


import java.util.ArrayList;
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
        return generateBasedOnPreviousRow(numRows);
    }

    List<List<Integer>> generateBasedOnPreviousRow(int numRows) {
        if (numRows <= 0) throw new IllegalArgumentException("numRows must be greater than 0");

        final List<List<Integer>> list = new ArrayList<>();
        list.add(List.of(1));
        if (numRows == 1) return list;
        List<Integer> prev = List.of(1, 1);
        list.add(prev);
        if (numRows == 2) return list;

        for (int i = 3; i <= numRows; i++) {
            List<Integer> cur = new ArrayList<>(i);
            cur.addFirst(1);
            for (int j = 1; j < i - 1; j++) {
                cur.add(prev.get(j - 1) + prev.get(j));
            }
            cur.addLast(1);
            list.add(cur);
            prev = cur;
        }
        return list;
    }
}
