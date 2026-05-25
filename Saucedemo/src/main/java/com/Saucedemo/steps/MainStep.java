package com.Saucedemo.steps;

import com.Saucedemo.pages.MainPage;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;


public class MainStep {

    @Page
    MainPage mainPage;

    @Step("Clickear boton agregar al carrito")
    public void clicBtnCarrito(){

        mainPage.getDriver().findElement(mainPage.getBTN_AGREGAR_CARRITO6()).click();
    }

    @Step("Seleccionar nombre de la opcion cinco")
    public void clicNombreCinco(){

        mainPage.getDriver().findElement(mainPage.getLBL_NOMBRE_PRODUCTO5()).click();
    }

    @Step("Clic en agregar al carrito de compras dentro de la opcion cinco")
    public void clicCarritoComprasCinco(){

        mainPage.getDriver().findElement(mainPage.getBTN_AGREGAR_CARRITO_PRODUCTO5()).click();
    }

    @Step("Clic en el carrito de compras dentro de la opcion cinco")
    public void clicCarritoCompras(){

        mainPage.getDriver().findElement(mainPage.getBTN_CARRITO_PRODUCTO5()).click();
    }


}
