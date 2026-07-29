import org.junit.jupiter.api.Test;


import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ArraysTest {
    @Test
    void testArrays(){
    int [] expected = {2,4,6,8};
    int [] actual = {4,6,8,2};
    Arrays.sort(actual);  // it will sort the array 2,4,6,8
    assertArrayEquals(expected,actual);
    }
}
