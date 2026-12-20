package org.example;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

public class BaseTest {

    public WebDriver driver;
    public SoftAssert soft;

    @BeforeMethod
    public void start(Method method){

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        soft = new SoftAssert();
        driver.get("https://www.saucedemo.com/");

    }

    // Test

    @AfterMethod
    public void finish(ITestResult result) {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }


}