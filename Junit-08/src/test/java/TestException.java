import org.example.SortingArray;
import org.junit.jupiter.api.Test;

public class TestException {
    @Test
    void testSortingArray_Exception(){
        try {
            SortingArray array = new SortingArray();
            int unsorted[] = {1,9,4};
            int sortedArray[] = array.sortingArray(unsorted);
            for(int elem:sortedArray ){
              System.out.println(elem);
             }
        }
        catch(NullPointerException e){
            System.out.println("Exception generated");
        }
    }
}
