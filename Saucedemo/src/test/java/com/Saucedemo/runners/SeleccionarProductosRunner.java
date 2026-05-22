package com.Saucedemo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/ver_producto.feature",
        glue = "com.Saucedemo.stepDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE

)
public class SeleccionarProductosRunner {
}
