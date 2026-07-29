import org.example.SortingArray;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTimeout;

public class TestPerformance {
    @Test
    void testSortingMethod_Performance(){
        SortingArray array = new SortingArray();
        int unsorted[] = {2,8,5};
        assertTimeout(Duration.ofMillis(100),()-> array.sortingArray(unsorted));
    }
}
