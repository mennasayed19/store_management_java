package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class AppTest

{
    WebDriver driver;
    WebDriverWait wait;



    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                { "standard_user", "secret_sauce", true },
                { "locked_out_user", "secret_sauce", false }
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, boolean isValid) {
        Login login = new Login(driver);
        login.VerfiyLogin(username, password);

        if (isValid) {
            // Assert successful login (e.g., URL changed to inventory.html)
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        } else {
            // Assert error message is displayed
            // String error = driver.findElement(By.cssSelector("[data-test='error']")).getText();
            // Assert.assertTrue(error.contains("locked out"));
        }
    }

    @Test
    public void Register(){
        Assert.assertTrue(
                driver.getTitle().contains("Automation Exercise")
        );
////*[@id="header"]/div/div/div/div[2]/div/ul/li[4]/a
        driver.findElement(
                By.xpath("//a[contains(text(),'Signup / Login')]")
        ).click();
        ////*[@id="form"]/div/div/div[3]/div/h2
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[text()='New User Signup!']")
                )).isDisplayed()
        );

        driver.findElement( By.cssSelector("input[data-qa='signup-name']")).sendKeys("menna");

        driver.findElement(
                By.cssSelector("input[data-qa='signup-email']")
        ).sendKeys("menna@gmail.com");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();


        ////*[@id="form"]/div/div/div/div[1]/h2/b
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//b[text()='Enter Account Information']")
                )).isDisplayed()
        );

        fillAccountInformation();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//b[text()='Account Created!']")
                )).isDisplayed()
        );

        driver.findElement(
                By.cssSelector("a[data-qa='continue-button']")
        ).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(.,'Logged in as')]")
                )).isDisplayed()
        );

        driver.findElement(
                By.xpath("//a[contains(text(),'Delete Account')]")
        ).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//b[text()='Account Deleted!']")
                )).isDisplayed());
    }
    public void fillAccountInformation() {

        driver.findElement(By.id("id_gender1")).click();

        driver.findElement(By.id("password")).sendKeys("menna%123");

        WebElement days= driver.findElement(By.id("days"));
      Select day=new Select(days);
      day.selectByVisibleText("22");

      WebElement months= driver.findElement(By.id("months"));
        Select month=new Select(months);
        day.selectByVisibleText("12");

        WebElement years= driver.findElement(By.id("years"));
        Select year=new Select(years);
        day.selectByVisibleText("2004");




        driver.findElement(By.id("newsletter")).click();

        driver.findElement(By.id("optin")).click();

        driver.findElement(By.id("first_name"))
                .sendKeys("Menna");

        driver.findElement(By.id("last_name"))
                .sendKeys("Sayed");

        driver.findElement(By.id("company"))
                .sendKeys("NTI");

        driver.findElement(By.id("address1"))
                .sendKeys("Cairo");

        driver.findElement(By.id("address2"))
                .sendKeys("Nasr City");

        WebElement countrys= driver.findElement(By.id("country"));
        Select country=new Select(countrys);
        day.selectByVisibleText("India");

        driver.findElement(By.id("state"))
                .sendKeys("Cairo");

        driver.findElement(By.id("city"))
                .sendKeys("Cairo");

        driver.findElement(By.id("zipcode"))
                .sendKeys("12345");

        driver.findElement(By.id("mobile_number"))
                .sendKeys("01012345678");

        // Create Account
        driver.findElement(
                By.cssSelector("button[data-qa='create-account']")
        ).click();
    }
    @AfterMethod
    public void endSession() {
        if (driver != null) {
            System.out.println("5565");
            //driver.quit();
        }
    }


}
