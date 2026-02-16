package org.example.testng;

import org.example.pom.FormPom;
import org.example.utils.Driver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormTest {
    public static WebDriver driver;
    public static String Url="https://demoqa.com/";

    @BeforeMethod
    public void beforeMethod() {
        driver = Driver.getAutoLocalDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void studenFormTest() throws InterruptedException {
        System.out.println("Start Test");
        driver.get(Url);
        FormPom formPom = new FormPom(driver);
        formPom.pause(1000);
        formPom.clickForms();
        formPom.pause(1000);
        formPom.clickPracticeForm();


        System.out.println("Finish Test");
    }

    @AfterMethod
    public void aftertMethod() {
        driver.quit();
    }
}