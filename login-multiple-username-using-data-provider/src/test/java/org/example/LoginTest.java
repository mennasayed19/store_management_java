package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest{

    @DataProvider(name = "LoginCredentials")
    public Object[][] LoginCredentials() {
        return new Object[][]{
                {"standard_user"},
                {"locked_out_user"},
                {"problem_user"},
                {"performance_glitch_user"},
                {"error_user"},
                {"visual_user"}
        };
    }

    @Test(dataProvider = "LoginCredentials")
    public void verifyValidLogin(String username) {
        Login login = new Login(driver);


        login.VerfiyLogin(username,"secret_sauce");
    }

    @Test
    public void verifyInValidLogin() {
        Login login = new Login(driver);

        login.VerfiyLogin(" ", " ");

    }

}