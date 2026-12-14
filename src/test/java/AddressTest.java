import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void isPostalCodeValid_regularPostalCode() {
        String input = "Q1F4G5";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void isPostalCodeValid_twoConsecutiveDigitsPostalCode() {
        String input = "Q14G5";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_twoConsecutiveDLettersPostalCode() {
        String input = "Q14GS";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void isPostalCodeValid_emptyString() {
        String input = "";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }




}
