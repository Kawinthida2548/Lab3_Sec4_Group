import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzz41_70Test {

    @Test
    public void testNormalNumbers() {
        assertEquals("41", FizzBuzz.convert(41));
        assertEquals("68", FizzBuzz.convert(68));
    }
}