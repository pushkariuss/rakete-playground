package ru.pushkariuss.rakete.leetcode.sortingandsearching;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.intThat;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FirstBadVersionTest {

    @Spy
    private FirstBadVersion solution;

    @Test
    void nIsOddFBVIsPreviousVersion() {
        testFirstBadVersion(5, 4);
    }

    @Test
    void nIsOddFBVIsLastVersion() {
        testFirstBadVersion(5, 5);
    }

    @Test
    void nIsOddFBVIsMiddleVersion() {
        testFirstBadVersion(5, 3);
    }

    @Test
    void nIsOddFBVIsFirstVersion() {
        testFirstBadVersion(5, 1);
    }

    @Test
    void nIsOddFBVIsSecondVersion() {
        testFirstBadVersion(5, 2);
    }

    ////
    ///

    @Test
    void nIsEvenFBVIsPreviousVersion() {
        testFirstBadVersion(6, 5);
    }

    @Test
    void nIsEvenFBVIsLastVersion() {
        testFirstBadVersion(6, 6);
    }

    @Test
    void nIsEvenFBVIsMiddleVersion() {
        testFirstBadVersion(6, 3);
    }

    @Test
    void nIsEvenFBVIsMiddlePlusOneVersion() {
        testFirstBadVersion(6, 4);
    }

    @Test
    void nIsEvenFBVIsFirstVersion() {
        testFirstBadVersion(6, 1);
    }

    @Test
    void nIsEvenFBVIsSecondVersion() {
        testFirstBadVersion(6, 2);
    }


    @Test
    void nIs3FBVIsPreviousVersion() {
        testFirstBadVersion(3, 2);
    }

    @Test
    void nIs3FBVIsLastVersion() {
        testFirstBadVersion(3, 3);
    }

    @Test
    void nIs3FBVIsFirstVersion() {
        testFirstBadVersion(3, 1);
    }

    @Test
    void nIs2FBVIsLast() {
        testFirstBadVersion(2, 2);
    }

    @Test
    void nIs2FBVIsFirst() {
        testFirstBadVersion(2, 1);
    }

    @Test
    void singleVersionIsBad() {
        testFirstBadVersion(1, 1);
    }

    @Test
    void nIsMaxIntFBVIsFirst() {
        testFirstBadVersion(Integer.MAX_VALUE, 1);
    }

    @Test
    void nIsMaxIntFBVIsLast() {
        testFirstBadVersion(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }


    @Test
    void wrongInputZero() {
        assertThrows(IllegalArgumentException.class, ()-> testFirstBadVersion(0, 0), "n must be 1 <= n <= 2^31 - 1");
    }

    @Test
    void wrongInputMinInt() {
        assertThrows(IllegalArgumentException.class, ()-> testFirstBadVersion(Integer.MIN_VALUE, 0), "n must be 1 <= n <= 2^31 - 1");
    }

    void testFirstBadVersion(int n, int firstBadVersion) {
        doReturn(true).when(solution).isBadVersion(intThat(i -> i >= firstBadVersion));

        assertEquals(firstBadVersion, solution.firstBadVersion(n));
    }
}