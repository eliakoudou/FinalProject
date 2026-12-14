package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.util.Util;

@ToString
@Getter
@Setter
@EqualsAndHashCode

public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if a postal code is valid or not
     *
     * @param postalCode: the string of a postal code
     * @return true if a postal code is valid, false if it is not valid
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char value = postalCode.charAt(i);
            if (i % 2 == 0) {
                if (!Character.isLetter(value)) {
                    return false;
                }
            } else {
                if (!Character.isDigit(value)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }

    public enum Province {
        AB, BC, MB, NB, NL, NS, ON, PE, QC, SK
    }
}
