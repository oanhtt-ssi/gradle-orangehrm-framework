package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import core.GlobalConstants;
import io.qameta.allure.internal.shadowed.jackson.databind.DeserializationFeature;
import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;


import java.io.File;

public class Product {
    public static Product getEmployee() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            return mapper.readValue(new File(GlobalConstants.DATA_TEST_PATH + "employee.json"), Product.class);

        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    @JsonProperty("Register")
    private Register register;

    @JsonProperty("Login")
    private Login login;

    public static class Register{
        @JsonProperty("fullname")
        String fullname;
    }

    public static class Login{
        @JsonProperty("username")
        String username;

        @JsonProperty("password")
        String password;
    }

    public String getFullName(){
        return register.fullname;
    }

    public String getUsername(){
        return login.username;
    }
    public String getPassword(){
        return login.password;
    }
}