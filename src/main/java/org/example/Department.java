package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private static int nextId = 0;
    private String departmentId;
    private String departmentName;

    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
        } else {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    /**
     * Checks if the department is valid or not
     * @param departmentName: The department name
     * @return true if the department is valid, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char value = departmentName.charAt(i);
            if (!Character.isLetter(value) && !Character.isSpaceChar(value)) {
                return false;
            }
        }
        return true;
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
