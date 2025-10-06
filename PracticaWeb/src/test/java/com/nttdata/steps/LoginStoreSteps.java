package com.nttdata.steps;

import com.nttdata.page.LoginStorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStoreSteps {

    private WebDriver driver;

    //constructor
    public LoginStoreSteps(WebDriver driver){
        this.driver = driver;
    }
    /**
     * Escribir el usuario
     * @param email el usuario
     */
    public void typeEmail(String email){
        WebElement userInputElement = driver.findElement(LoginStorePage.emailInput);
        userInputElement.sendKeys(email);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginStorePage.loginButton));
    }
    /**
     * Escribir el password
     * @param password el password del usuario
     */
    public void typePassword(String password){
        this.driver.findElement(LoginStorePage.passInput).sendKeys(password);
    }

    /**
     * Hacer click en el botón login
     */
    public void btnLogin(){
        this.driver.findElement(LoginStorePage.loginButton).click();
    }


}
