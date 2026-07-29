import com.learning.dao.JavaCourse;
import com.smit.service.PurchaseCourse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PurchaseCourseTest {
    @Test
    void testProceedWithCourse(){
        PurchaseCourse pc = new PurchaseCourse();
        boolean status = pc.proceedWithCourse(new JavaCourse());
        assertTrue(status);
    }
    }
