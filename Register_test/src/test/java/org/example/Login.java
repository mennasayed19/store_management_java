package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    WebDriver driver;
    By Username=By.id("user-name");
    By password=By.id("password");
    By LoginButton=By.id("login-button");

    Login(WebDriver driver){
    this.driver=driver;
}
public  void VerfiyLogin(String name ,String pass){
    driver.findElement(Username).sendKeys(name);
    driver.findElement(password).sendKeys(pass);
    driver.findElement(LoginButton).click();


}

}
