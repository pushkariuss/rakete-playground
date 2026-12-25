package ru.pushkariuss.rakete.leetcode.others;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

class ValidParenthesesTest {
    private ValidParentheses solution;

    @BeforeEach
    void setUp() {
        solution = new ValidParentheses();
    }

    @ParameterizedTest(name = "string = {0} -> expected true")
    @ValueSource(strings = {
            "()", "()[]{}", "([])", "([{}])", "[({})]", "[{()}]", "   ( [    ]  { [( )  ]} ) ",
            "(((((((((())))))))))"
    })
    @NullAndEmptySource
    @DisplayName("Standard cases")
    void standardCases(String string) {
        assertTrue(solution.isValid(string));
    }

    @ParameterizedTest(name = "string = {0} -> expected false")
    @ValueSource(strings = {
            "(]", "([)]", "]", "(", "(()", "())", ")()", "(((((((((()))))))))]",
    })
    @DisplayName("Invalid cases")
    void invalidCases(String string) {
        assertFalse(solution.isValid(string));
    }
}