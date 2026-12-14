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
    void isDepartmentNameValid_onlyNumbers() {
        String input = "12343";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_lettersAndNumbers() {
        String input = "math12343";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_emptyString() {
        String input = "";
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_LettersAndNumbers() {
        String input = null;
        Boolean expected = false;
        Boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }



}
