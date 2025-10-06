package com.nttdata.steps;

import com.nttdata.page.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsSteps {

    private WebDriver driver;

    //constructor
    public ProductsSteps(WebDriver driver){
        this.driver = driver;
    }

    public void selectProduct(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(ProductsPage.selectProduc));
        driver.findElement(ProductsPage.selectProduc).click();
    }
    public void selectQuantity(int quantity){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for(int i=1; i < quantity; i++){
            driver.findElement(ProductsPage.quantity).click();
        }
    }

    public void btnCart(){
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        //wait.until(ExpectedConditions.elementToBeClickable(ProductsPage.btnCart));
        driver.findElement(ProductsPage.btnCart).click();
    }

    public void popup(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"blockcart-modal\"]/div/div")));;
    }

}
