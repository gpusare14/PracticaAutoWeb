package com.nttdata.page;
import org.openqa.selenium.By;
public class StoresPage {

    /*public static By categoryPages(String categoryName) {
        return By.xpath("//a[contains(text(), '" + categoryName + "')]");
    }*/
    public static By categoryPage = By.xpath("//*[@id=\"category-3\"]/a");
    public static By productsMen = By.xpath("//*[@id=\"left-column\"]/div[1]/ul/li[2]/ul/li[1]/a");

}
