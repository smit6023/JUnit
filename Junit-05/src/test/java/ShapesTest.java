import org.example.Shapes;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class ShapesTest {
    @BeforeAll
    static void beforeAll(){
        System.out.println("Before all test");
    }
    @AfterAll
    static void afterAll(){
        System.out.println("After all test");
    }


    @BeforeEach
    void init(){
        System.out.println("Before Test");
    }

    @Test
    void testCalculateSquareArea(){
       Shapes shapes = new Shapes();
       assertEquals(576,shapes.calculateSquareArea(24));
       System.out.println("Actual test running");
       // here in assertNotEquals() if expected result matches with actual then test case will fail
        //assertNotEquals(576,shapes.calculateSquareArea(24));
    }
    @Test
    void testCalculateCircleArea(){
       Shapes shapes = new Shapes();
        assertEquals(78.5,shapes.calculateCircleArea(5), "Area of circle calculation is wrong");
        System.out.println("Actual test running");
    }
@Test
    void test(){
        String str = "Shapes";
        assertTrue(str.equals("Shapes"));
       //assertTrue(str.equals("SHAPES")); here test case will failed
    }
    @AfterEach
    void destroy(){
        System.out.println("After test cleanup");
    }

}



