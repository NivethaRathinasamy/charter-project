package com.example.rewards;

import com.example.rewards.util.RewardCalculator;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class RewardCalculatorTest {

    @Test
    void testCalculatePoints() {
        int points = RewardCalculator.calculate(120);
        assertEquals(90, points);
    }

    @Test
    void testZeroPoints() {
        int points = RewardCalculator.calculate(40);
        assertEquals(0, points);
    }
}
