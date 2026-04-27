import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTests {
    @Test
    void testAdd(){
        Calculator calculator = new Calculator();
        assertEquals(10,calculator.add(5,5));
    }
    @Test
    void testSubtract(){
        Calculator calculator = new Calculator();
        assertEquals(8,calculator.subtraction(10,2));
    }
    @Test
    void testMultipl(){
        Calculator calculator = new Calculator();
        assertEquals(10,calculator.multipl(2,5));
    }
    @Test
    void testDivisionByZero() {
        Calculator calculator = new Calculator();

        // Проверяем, что при делении на 0 вылетает ArithmeticException
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.division(10, 0);
        });

    }
}