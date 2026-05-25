package com.Saucedemo.steps;

import com.Saucedemo.pages.ShoppingCartPage;
import org.fluentlenium.core.annotation.Page;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ShoppingCartStep {

    @Page
    ShoppingCartPage shoppingCartPage;

    public void validarProductos(){
        List<WebElement> cantidadProductos = shoppingCartPage.getDriver().findElements(shoppingCartPage.getTAJETA_PRODUCTOS());
        Boolean existencia = 2 == cantidadProductos.size();
        Assert.assertTrue(existencia);

    }
}
