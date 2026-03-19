package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class ProductDetailsScreen extends PageObject {
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitleDetail;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement cantidadActualProducto;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement btnAumentarCantidad;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btnAddToCart;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement btnCart;

    public String obtenerNombreProducto() {
        // Se espera a que se cargue la pantalla del producto
        withTimeoutOf(Duration.ofSeconds(10)).waitFor(productTitleDetail);
        return productTitleDetail.getText();
    }

    public void agregarCantidadYComprar(int unidadesDeseadas) {
        // Se hace scroll hasta el botón de añadir al carrito sea visible en la pantalla
        String uiScrollableCommand = "new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"Product Highlights\"))";
        getDriver().findElement(AppiumBy.androidUIAutomator(uiScrollableCommand));

        // Se espera a que el contador del producto sea visible para extraer el texto de él
        // Tanto esta como las demás ID en este metodo se añaden dinámicamente para evitar que se marquen
        // como "no disponibles"
        WebElementFacade txtCantidad = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV"));
        int cantidadActual = Integer.parseInt(txtCantidad.waitUntilVisible().getText());

        // Se calcula la cantidad de clicks necesarios, por si la cantidad original llegase a cambiar a "0"
        int clicksNecesarios = unidadesDeseadas - cantidadActual;

        // Se presiona el botón "+" la cantidad de veces calculada
        if (clicksNecesarios > 0) {
            System.out.println("Se harán " + clicksNecesarios + " clics en el botón '+'");
            WebElementFacade btnPlus = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/plusIV"));

            for (int i = 0; i < clicksNecesarios; i++) {
                btnPlus.waitUntilClickable().click();
            }
        }

        // Se añaden la cantidad deseada al carrito
        WebElementFacade btnCart = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt"));
        btnCart.waitUntilClickable().click();
        System.out.println("Se agregaron con éxito los productos al carrito");
    }

    public void irAlCarrito() {
        // Se busca el ícono del carrito y se va a él
        WebElementFacade btnCartIcon = find(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartRL"));
        btnCartIcon.waitUntilClickable().click();
        System.out.println("Se va al carrito de compras");
    }
}
