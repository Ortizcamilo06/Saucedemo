package com.Saucedemo.stepDefinitions;
import com.Saucedemo.pages.LoginPage;
import com.Saucedemo.pages.MainPage;
import com.Saucedemo.steps.LoginStep;
import com.Saucedemo.steps.MainStep;
import com.Saucedemo.steps.ShoppingCartStep;
import com.Saucedemo.utils.Excel;
import io.cucumber.java.es.*;
import net.thucydides.core.annotations.Steps;
import org.fluentlenium.core.annotation.Page;

import static com.Saucedemo.utils.ExcelConfig.*;


public class StepDefinitions {

    @Steps
    MainStep mainStep;

    @Steps
    ShoppingCartStep shoppingCartStep;


    @Steps
    LoginStep loginStep;


    @Dado("que el usuario este en la pagina de login de Saucedemo")
    public void queElUsuarioEsteEnLaPaginaDeLoginDeSaucedemo() {
        loginStep.abrirURL();
    }
    @Cuando("realice el loggin ingresando contraseña y usuario")
    public void realiceElLogginIngresandoContraseñaYUsuario() {
        loginStep.ingresarUsuario(Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_USER),Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_PASSWORD));
        loginStep.clickElemento();

    }
    @Cuando("en la pagina principal agregue la opción seis desde el botón agregar al carrito")
    public void enLaPaginaPrincipalAgregueLaOpciónSeisDesdeElBotónAgregarAlCarrito() {

       mainStep.clicBtnCarrito();

    }
    @Cuando("ingresa al producto cinco, agrega al carrito e ingresa al carrito de compras")
    public void ingresaAlProductoCincoAgregaAlCarritoEIngresaAlCarritoDeCompras() {
        mainStep.clicNombreCinco();
        mainStep.clicCarritoComprasCinco();
        mainStep.clicCarritoCompras();

    }
    @Entonces("deberia ver los dos productos seleccionados")
    public void deberiaVerLosDosProductosSeleccionados() {

        shoppingCartStep.validarProductos();

    }
}
