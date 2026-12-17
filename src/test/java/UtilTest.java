import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.example.util.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void toTitleCase_lowerCaseOnly() {
        String input = "computer science and math";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_upperCaseOnly() {
        String input = "LIBERAL ARTS";
        String expected = "Liberal Arts";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_mixOfCases() {
        String input = "sOCIAL sCIENCE And mUSIC";
        String expected = "Social Science And Music";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_emptyString() {
        String input = "";
        String expected = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }
}
