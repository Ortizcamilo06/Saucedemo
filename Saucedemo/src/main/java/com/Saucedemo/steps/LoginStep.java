package com.Saucedemo.steps;


import com.Saucedemo.pages.LoginPage;
import net.serenitybdd.screenplay.actions.Click;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStep {

    @Page
    LoginPage loginPage;

    @Step("abrir URL")
    public void abrirURL(){

        loginPage.openUrl("https://www.saucedemo.com/");

    }

    @Step("ingresar usuario")
    public void ingresarUsuario(String user, String password){
        WebDriverWait wait =  new WebDriverWait(loginPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.getINPUT_USER()));
        loginPage.getDriver().findElement(loginPage.getINPUT_USER()).sendKeys(user);
        loginPage.getDriver().findElement(loginPage.getINPUT_PASSWORD()).sendKeys(password);

    }
    @Step("Clickear elemento")
    public void clickElemento(){

        loginPage.getDriver().findElement(loginPage.getBTN_LOGIN()).click();
    }



}
