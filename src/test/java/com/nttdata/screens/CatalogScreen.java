package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class CatalogScreen extends PageObject {
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement tituloProducts;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private List<WebElement> listaProductos;

    public boolean validarSauceLabs() {
        // Se espera hasta 10 segundos a que el título sea visible
        withTimeoutOf(Duration.ofSeconds(10)).waitFor(tituloProducts);

        // Al terminar este tiempo, o encontrarse, se retorna su estado
        return tituloProducts.isDisplayed();
    }

    public int obtenerCantidadProductosCargados() {
        return listaProductos.size();
    }

    public void seleccionarProducto(String productName) {
        try {
        // Se recurre al UIAutomator para simular el scroll
        String uiScrollableCommand = "new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))";

        // Se ejecuta el scroll usando AppiumBy
        element(AppiumBy.androidUIAutomator(uiScrollableCommand));

        // Se hace click en al imagen correspondiente al producto buscado
        String xpathImagen = "//android.widget.ImageView[@content-desc='" + productName + "']";

        withTimeoutOf(Duration.ofSeconds(5)).waitFor(By.xpath(xpathImagen)).click();

        System.out.println("Se hizo click en la imagen del producto: " + productName);
        } catch (Exception e) {
            // Se valida en caso de no encontrqarse el artículo buscado
            Assert.fail("Error validado: No se encontró el producto '" + productName + "' en la lista de la app");
        }
    }
}
