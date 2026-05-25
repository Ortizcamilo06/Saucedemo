package com.Saucedemo.pages;


import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    private By INPUT_USER =By.xpath("//input[@id=\"user-name\"]");
    private By INPUT_PASSWORD =By.xpath("//input[@id=\"password\"]");
    private By BTN_LOGIN =By.xpath("//input[@id=\"login-button\"]");


    public By getINPUT_USER() {
        return INPUT_USER;
    }

    public By getINPUT_PASSWORD() {
        return INPUT_PASSWORD;
    }

    public By getBTN_LOGIN() {
        return BTN_LOGIN;
    }
}
