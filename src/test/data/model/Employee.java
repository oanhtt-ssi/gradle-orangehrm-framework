package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import core.GlobalConstants;
import io.qameta.allure.internal.shadowed.jackson.databind.DeserializationFeature;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;


import java.io.File;

public class Employee {
    public static Employee getEmployee() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            return mapper.readValue(new File(GlobalConstants.DATA_TEST_PATH + "employee.json"), Employee.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    @JsonProperty("firstname")
        private String employeeFirstName;

        @JsonProperty("lastname")
        private String employeeLastName;

        @JsonProperty("username")
        private String employeeUserName;

        @JsonProperty("password")
        private String employeePassword;

        @JsonProperty("dob")
        private String employeeDOB;

        @JsonProperty("email")
        private String employeeEmailAddress;

        @JsonProperty("address")
        private String employeeAddress;

    public String getEmployeeFirstName() {
        return employeeFirstName;
    }

    public String getEmployeeLastName() {
        return employeeLastName;
    }

    public String getEmployeeUserName() {
        return employeeUserName;
    }

    public String getEmployeePassword() {
        return employeePassword;
    }

    public String getEmployeeDOB() {
        return employeeDOB;
    }

    public String getEmployeeEmailAddress() {
        return employeeEmailAddress;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }
}