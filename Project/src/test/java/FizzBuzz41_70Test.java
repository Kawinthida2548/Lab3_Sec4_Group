import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzz41_70Test {

    @Test
    public void testNormalNumbers() {
        assertEquals("41", FizzBuzz.convert(41));
        assertEquals("68", FizzBuzz.convert(68));
    }
    @Test
    public void testFizzNumbers() {
        assertEquals("Fizz", FizzBuzz.convert(42));
        assertEquals("Fizz", FizzBuzz.convert(69));
    }
     @Test
    public void testBuzzNumbers() {
        assertEquals("Buzz", FizzBuzz.convert(50));
        assertEquals("Buzz", FizzBuzz.convert(70));
    }
    @Test
    public void testFizzBuzzNumbers() {
        assertEquals("FizzBuzz", FizzBuzz.convert(45));
        assertEquals("FizzBuzz", FizzBuzz.convert(60));
    }
}