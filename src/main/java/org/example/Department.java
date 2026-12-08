package org.example;

import java.lang.foreign.ValueLayout;

public class Department {
    private String departmentId;
    private String departmentName;

    private static int nextId= 0;

    /**
     * Checks if the department is valid or not
     * @param departmentName: The department name
     * @return true if the department is valid, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        for (int i = 0; i < departmentName.length(); i++) {
            char value = departmentName.charAt(i);
            if (!Character.isLetter(value) && !Character.isSpaceChar(value)) {
                return false;
            }
        }
        return true;
    }

    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
        } else {
            this.departmentId = String.format("D%02d", nextId );
            nextId++;
            this.departmentName = departmentName;
        }

    }
}
