package com.Saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ShoppingCartPage extends PageObject {


    public By getTAJETA_PRODUCTOS() {
        return TAJETA_PRODUCTOS;
    }

    private By TAJETA_PRODUCTOS =By.xpath("//div[@class=\"cart_item\"]");


}
