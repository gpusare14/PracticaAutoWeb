package com.nttdata.stepsdefinitions;

import com.nttdata.steps.LoginStoreSteps;
import com.nttdata.steps.ProductsSteps;
import com.nttdata.steps.StoresSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class LoginStoreStepdefs {

    private WebDriver driver;


    @Dado("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/pe/iniciar-sesion?back=https%3A%2F%2Fqalab.bensg.com%2Fstore%2Fpe%2F");
        screenShot();
    }

    @Y("me logueo con mi email: {string} y clave: {string}")
    public void meLogueoConMiEmailYClave(String email, String password) {
        LoginStoreSteps loginStoreSteps = new LoginStoreSteps(driver);
        loginStoreSteps.typeEmail(email);
        loginStoreSteps.typePassword(password);
        loginStoreSteps.btnLogin();
        screenShot();
    }

    @Cuando("navego a la categoria: Clothes y subcategoria: Men")
    public void navegoALaCategoriaClothesYSubcategoriaMen() {
        StoresSteps storesSteps = new StoresSteps(driver);
        storesSteps.menuCategory();
        screenShot();
        storesSteps.menuSubCategory();
        screenShot();
    }

    @Y("agrego: {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int quantity) {
        ProductsSteps productsSteps = new ProductsSteps(driver);
        productsSteps.selectProduct();
        screenShot();
        productsSteps.selectQuantity(quantity);
        screenShot();
        productsSteps.btnCart();
        screenShot();

    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        ProductsSteps productsSteps = new ProductsSteps(driver);
        productsSteps.popup();
        screenShot();
    }
}
