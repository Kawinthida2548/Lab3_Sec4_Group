import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzz71_100Test {

    @Test
    public void testNormalNumbers() {
        assertEquals("71", FizzBuzz.convert(71));
        assertEquals("98", FizzBuzz.convert(98));
    }

    @Test
    public void testFizzNumbers() {
        assertEquals("Fizz", FizzBuzz.convert(72));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    public void testBuzzNumbers() {
        assertEquals("Buzz", FizzBuzz.convert(80));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

    @Test
    public void testFizzBuzzNumbers() {
        assertEquals("FizzBuzz", FizzBuzz.convert(75));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }
}
