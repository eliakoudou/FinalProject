package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
@EqualsAndHashCode

public class Address {
    private int streetNo;
    private String street;
    private String city;
    public Province province;
    private String postalCode;

    public enum Province {
        AB,BC,MB,NB,NL,NS,ON,PE,QC,SK
    }


}
