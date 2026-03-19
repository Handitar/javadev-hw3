import org.example.SumCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SumCalculatorTest {

    private SumCalculator sumCalculator;

    @BeforeEach
    void setUp() {
        sumCalculator = new SumCalculator();
    }

    @Test
    void testSumWithOne() {
        assertEquals(1, sumCalculator.sum(1), "Sum of 1 should be 1");
    }

    @Test
    void testSumWithThree() {
        assertEquals(6, sumCalculator.sum(3), "Sum of 1 + 2 + 3 should be 6");
    }

    @Test
    void testSumWithZeroThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> sumCalculator.sum(0),
                "Calling sum(0) should throw IllegalArgumentException"
        );
        assertEquals("Input must be a positive integer", exception.getMessage());
    }
}
