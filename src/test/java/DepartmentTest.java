import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void isDepartmentNameValid_regularName() {
        String input = "Computer science";
        Boolean expected = true;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_invalidNameOnlyNumbers() {
        String input = "12343";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_invalidNameLettersAndNumbers() {
        String input = "math12343";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }


}
