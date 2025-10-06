package com.nttdata.steps;

import com.nttdata.page.StoresPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class StoresSteps {
    private WebDriver driver;
    //constructor
    public StoresSteps(WebDriver driver){
        this.driver = driver;
    }
    public void menuCategory(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(StoresPage.categoryPage));
        driver.findElement(StoresPage.categoryPage).click();

    }
    public void menuSubCategory(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(StoresPage.categoryPage));
        driver.findElement(StoresPage.productsMen).click();
    }
}
