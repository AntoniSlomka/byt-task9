package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A simple calculator.
 * <p>
 * This JavaDoc is the specification: write your tests against it, not against your code.
 * <p>
 * <b>Error handling (applies to all methods):</b>
 * <ul>
 *     <li>If the result does not exist for the given arguments (the operation is mathematically undefined
 *         or the result is not a real number), the method throws {@link IllegalArgumentException}.</li>
 *     <li>If the result exists but does not fit in the return type of the method,
 *         the method throws {@link ArithmeticException}.</li>
 * </ul>
 * <p>
 * General rules:
 * <ul>
 *     <li>Do NOT change the package, the class name or the method signatures.
 *         The instructor's reference tests depend on them.</li>
 *     <li>All arguments are finite numbers (never NaN or Infinity). The {@code double} arguments are small
 *         enough that results of type {@code double} never overflow.</li>
 *     <li>Results of type {@code double} are compared with a tolerance (delta) of 1e-9.</li>
 *     <li>You may use {@link java.lang.Math}, as long as the results match the specification.</li>
 * </ul>
 */

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 *
 * mathematically undefined or not a number: IllegalArgumentException
 *
 * result does not fit: ArithmeticException
 *
 * 1. Mathematically undefined or not a number: division by zero, sqrt of negative, factorial of a negative
 * 2. Result does not fit: a big factorial, ...
 * 3. Tolerance check: division, sqrt, power resulting in a small number
 *
 * Operations:
 * 1. Add
 * 2. Sub
 * 3. Mult
 * 4. Divide
 * 5. Power
 * 6. Sqrt
 * 7. Factorial
 *
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ADDITION

    // Testing the basic addition operation for positive and negative numbers
    @ParameterizedTest
    @CsvSource({
            "2.0, 3.0, 5.0",
            "-7.0, -3.0, -10.0"
    })
    void addReturnsSumOfPositiveAndNegativeNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Testing if adding 0.0 doesn't change the value
    @ParameterizedTest
    @CsvSource({
            "7.333333333333, 0.0, 7.333333333333",
            "-9.999999999, 0.0, -9.999999999"
    })
    void addReturnsSumOfZeroAndAnyNumber(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Testing if adding two zeros doesn't produce anything other than zero
    @Test
    void addReturnsSumOfZeros() {
        assertEquals(0.0, calculator.add(0.0, 0.0), DELTA);
        assertEquals(0.0, calculator.add(-0.000000000, 0.0), DELTA);
    }

    //SUBTRACTION

    //Testing the basic subtraction operation on positive and negative numbers
    @ParameterizedTest
    @CsvSource({
            "25.0, 10.0, 15.0",
            "-7.0, -3.0, -4.0"
    })
    void subtractReturnsDiffOfPositiveAndNegativeNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Testing if subtracting zero doesn't change the value
    @ParameterizedTest
    @CsvSource({
            "7.333333333333, 0.0, 7.333333333333",
            "-9.999999999, 0.0, -9.999999999"
    })
    void subtractReturnsDiffOfZeroAndAnyNumber(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Testing if subtracting two zeros doesn't produce anything other than zero
    @Test
    void subtractReturnsDiffOfZeros() {
        assertEquals(0.0, calculator.subtract(0.0, 0.0), DELTA);
        assertEquals(0.0, calculator.subtract(-0.0000000, 0.0), DELTA);
    }

    //MULTIPLICATION

    // Testing the basic multiplication operations on positive and negative numbers
    @ParameterizedTest
    @CsvSource({
            "5.55, 3.33, 18.4815",
            "2.0, 2.0, 4.0",
            "-5.5, 3.22, -17.71",
            "3.0, -3.0, -9.0",
            "-5.0, -5.0, 25.0"
    })
    void multiplicationResultOfPositiveAndNegativeNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Testing if any number multiplied by zero is equal zero
    @ParameterizedTest
    @CsvSource({
            "-25.0, 0.0",
            "0.0, -250.0",
            "2500.0, 0.0",
            "0.0, 25000.0"
    })
    void multiplicationResultOfZeroAndAnyNumber(double a, double b) {
        assertEquals(0.0, calculator.multiply(a, b), DELTA);
    }

    //DIVISION

    // Testing the basic division operation on positive and negative numbers
    @ParameterizedTest
    @CsvSource({
            "11.0, 2.0, 5.5",
            "24.0, 1.2, 20.0",
            "-3.8, 1.9, -2.0",
            "35.5, -0.5, -71.0",
            "-12.0, -2.5, 4.8",
            "-3.0, -0.5, 6.0"
    })
    void divisionResultOfPositiveAndNegativeNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // Testing that division by zero is not a number
    @ParameterizedTest
    @CsvSource({
            "5.0, 0.0",
            "-5.0, 0.0",
            "-5.0, -0.0",
            "5.0, -0.0"
    })
    void divisionByZeroNotANumber(double a, double b) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
    }

    // Testing the precision of very small division results
    @ParameterizedTest
    @CsvSource({
            "1.0, 9.0, 0.11111111111",
            "0.0001, 2500000.0, 0.0"
    })
    void divisionResultWithinTolerance(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    //POWER

    // Testing the basic power operation on positive nad negative numbers
    @ParameterizedTest
    @CsvSource({
            "2.0, 2, 4.0",
            "-3.0, 2, 9.0",
            "-4.0, 3, -64.0",
            "2.0, -2, 0.25",
            "-2.0, -3, -0.125"
    })
    void powerResultForPositiveAndNegativeNumbers(double a, int b, double expected) {
        assertEquals(expected, calculator.power(a, b), DELTA);
    }

    // Testing a power operation the returns a number exceeding the double size
    @Test
    void powerResultNotFittingInReturnType() {
        assertThrows(ArithmeticException.class, () -> calculator.power(10, 309));
    }

    // Testing the precision of very small power results
    @Test
    void powerResultPrecision() {
        assertEquals(0.0, calculator.power(0.1, 10), DELTA);
    }

    // TEST ADDED AFTER VERIFYING THE IMPLEMENTATION WITH REFERENCE TESTS
    @Test
    @DisplayName("power: zero to a negative power throws IllegalArgumentException")
    void powerZeroToNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    //SQRT

    // Testing the basic square root operations on positive numbers that return a finite decimal representation
    @ParameterizedTest
    @CsvSource({
            "4.0, 2.0",
            "9.0, 3.0",
            "156.25, 12.5"
    })
    void sqrtResultForPositiveNumbers(double n, double expected) {
        assertEquals(expected, calculator.sqrt(n), DELTA);
    }

    // Testing square roots of numbers that don't return a finite decimal representation
    @ParameterizedTest
    @CsvSource({
            "2.0, 1.4142135623730950488016887242097",
            "41.0, 6.4031242374328486864882176746218",
            "2.34, 1.5297058540778354490084672327068"
    })
    void sqrtResultPrecision(double n, double expected) {
        assertEquals(expected, calculator.sqrt(n), DELTA);
    }

    // Testing if square root of a negative is not a real number
    @ParameterizedTest
    @CsvSource({
            "-1.0",
            "-2.5"
    })
    void sqrtOfNegativeNumberNotANumber(double n) {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(n));
    }

    //FACTORIAL

    // Testing the basic factorial operation on positive numbers
    @ParameterizedTest
    @CsvSource({
            "1, 1",
            "2, 2",
            "3, 6",
            "6, 720"
    })
    void factorialResultOfAPositiveNumber(int n, long expected) {
        assertEquals(expected, calculator.factorial(n), DELTA);
    }

    // Testing that factorial of zero is equal one
    @Test
    void factorialOfZero() {
        assertEquals(1, calculator.factorial(0));
    }

    // Testing that factorial of a negative number doesn't exist
    @Test
    void factorialOfANegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-5));
    }

    // Testing a factorial operation that returns a number exceeding the long size
    @Test
    void factorialResultTooBig() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(22));
    }
}
