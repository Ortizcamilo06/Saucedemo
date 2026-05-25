package com.Saucedemo.pages;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
public class MainPage extends PageObject{

    private By LBL_NOMBRE_PRODUCTO5 =By.xpath("(//div[@class=\"inventory_item_name \"])[5]");
    private By BTN_AGREGAR_CARRITO6 =By.xpath("(//div[@class=\"inventory_item_description\"]//button)[6]");

    private By BTN_AGREGAR_CARRITO_PRODUCTO5 =By.xpath("//button[@id=\"add-to-cart\"]");

    private By BTN_CARRITO_PRODUCTO5 =By.xpath("//a[@class=\"shopping_cart_link\"]");

    public By getLBL_NOMBRE_PRODUCTO5() {
        return LBL_NOMBRE_PRODUCTO5;
    }

    public By getBTN_CARRITO_PRODUCTO5() {
        return BTN_CARRITO_PRODUCTO5;
    }

    public By getBTN_AGREGAR_CARRITO_PRODUCTO5() {
        return BTN_AGREGAR_CARRITO_PRODUCTO5;
    }

    public By getBTN_AGREGAR_CARRITO6() {
        return BTN_AGREGAR_CARRITO6;
    }
}
