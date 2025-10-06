package com.nttdata.page;
import org.openqa.selenium.By;

public class ProductsPage {

    public static By selectProduc = By.xpath("//*[@id=\"js-product-list\"]/div[1]/div/article/div/div[1]/a/picture/img");
    //public static By quantity = By.id("quantity_wanted");
    public static By quantity = By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[1]/div/span[3]/button[1]");
    public static By btnCart = By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[2]/button");

}
