package ru.pushkariuss.rakete.leetcode.design;

import java.util.ArrayList;
import java.util.List;

/**
 * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
 * Implement the MinStack class:
 * MinStack() initializes the stack object.
 * void push(int value) pushes the element value onto the stack.
 * void pop() removes the element on the top of the stack.
 * int top() gets the top element of the stack.
 * int getMin() retrieves the minimum element in the stack.
 * You must implement a solution with O(1) time complexity for each function.
 * <p>
 * Constraints:
 * -231 <= val <= 231 - 1
 * Methods pop, top and getMin operations will always be called on non-empty stacks.
 * At most 3 * 104 calls will be made to push, pop, top, and getMin.
 */
public class MinStack {

    private record MinStackItem(int value, int min) {
    }

    private final List<MinStackItem> stack;

    public MinStack() {
        stack = new ArrayList<>();
    }

    public void push(int value) {
        if (stack.isEmpty()) {
            stack.add(new MinStackItem(value, value));
        } else {
            stack.add(new MinStackItem(value, Math.min(value, stack.getLast().min())));
        }
    }

    public void pop() {
        stack.removeLast();
    }

    public int top() {
        return stack.getLast().value();
    }

    public int getMin() {
        return stack.getLast().min();
    }
}
