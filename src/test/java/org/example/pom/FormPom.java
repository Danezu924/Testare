package org.example.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FormPom {

    public static WebDriver driver;
    @FindBy(xpath = "//*[text()='Forms']")
    WebElement form;

    @FindBy(xpath = "//*[text()='Practice Form']")
    WebElement practiceForm;

    public FormPom(WebDriver driverParam){
        driver = driverParam;
        PageFactory.initElements(driverParam, this);
    }

    public void clickForms(){
        form.click();
    }

    public void clickPracticeForm(){
        practiceForm.click();
    }

    public void pause(int msParam) throws InterruptedException {
        Thread.sleep(msParam);
    }
}
