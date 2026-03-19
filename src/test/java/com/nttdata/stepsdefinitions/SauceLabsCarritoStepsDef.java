package com.nttdata.stepsdefinitions;

import com.nttdata.screens.CatalogScreen;
import com.nttdata.steps.SauceLabsCarritoSteps;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import net.thucydides.core.webdriver.WebDriverFacade;


public class SauceLabsCarritoStepsDef {

    @Steps
    SauceLabsCarritoSteps sauceLabsCarritoSteps;

    @Dado("que estoy en la aplicación de SauceLabs")
    public void queEstoyEnLaAplicaciónDeSauceLabs() {
        sauceLabsCarritoSteps.queEstoyEnLaAplicaciónDeSauceLabs();
    }

    @Y("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        sauceLabsCarritoSteps.validoQueCarguenCorrectamenteLosProductosEnLaGaleria();
    }

    @Cuando("agrego {int} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(int unidades, String producto) {
        sauceLabsCarritoSteps.agregoDelSiguienteProducto(unidades, producto);
    }

    @Entonces("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        sauceLabsCarritoSteps.validoElCarritoDeCompraActualiceCorrectamente();
    }


}
