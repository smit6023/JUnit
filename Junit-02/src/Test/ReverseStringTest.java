package Test;
import com.org.example.ReverseString;
import org.junit.Test;

import static org.junit.Assert.*;
public class ReverseStringTest {
    @Test
    public void Test(){
      ReverseString reverse = new ReverseString();
        assertEquals("avaJ", reverse.reverseString("Java"));
    }
}
