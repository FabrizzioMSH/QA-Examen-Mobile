package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class CartScreen extends PageObject {

    public BigDecimal obtenerPrecioTotalEsperado() {
        // LOCALIZADORES: Para evitar problemas con el contador, se capturan en vivo
        WebElementFacade lblPrecioUnitario = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/priceTV"));
        WebElementFacade lblCantidad = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV"));

        lblPrecioUnitario.waitUntilVisible();

        // Se limpia el texto para conservar solo el valor numérico decimal
        String textoPrecio = lblPrecioUnitario.getText().replace("$", "").trim();
        String textoCantidad = lblCantidad.getText().trim();

        // Se usa el BigDecimal para dar un cálculo (monetario) exacto
        BigDecimal precio = new BigDecimal(textoPrecio);
        BigDecimal cantidad = new BigDecimal(textoCantidad);

        // Se multiplica el precio con la cantidad y se fuerza que use solo 2 decimales
        return precio.multiply(cantidad).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal obtenerPrecioTotalMostrado() {
        WebElementFacade lblPrecioTotal = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/totalPriceTV"));
        lblPrecioTotal.waitUntilVisible();

        // Se limpia también este valor
        String textoTotal = lblPrecioTotal.getText().replace("$", "").trim();
        return new BigDecimal(textoTotal);
    }
}