
import org.example.ReverseString;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReverseStringTest {
    @Test
    void Test(){
        ReverseString reverse = new ReverseString();
        assertEquals("avaJ", reverse.reverseString("Java"));
        assertEquals("neilA", reverse.reverseString("Alien"));
    }
    @Test
    void testReverseString_multipleWords(){
        ReverseString reverse = new ReverseString();
        assertEquals("ysae si avaJ",reverse.reverseString("Java is easy"));
    }

}
