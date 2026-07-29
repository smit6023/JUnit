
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
}
