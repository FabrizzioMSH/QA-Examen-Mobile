package com.nttdata.steps;

import com.nttdata.screens.CartScreen;
import com.nttdata.screens.CatalogScreen;
import com.nttdata.screens.ProductDetailsScreen;
import org.junit.Assert;

import java.math.BigDecimal;

public class SauceLabsCarritoSteps {

    CatalogScreen catalog;
    ProductDetailsScreen productDetail;
    CartScreen cartScreen;

    public void queEstoyEnLaAplicaciónDeSauceLabs() {

        // Se valida que se esté en la app de SauceLabs, que inicia en la sección "Catalog"
        boolean estoyEnSauceLabs = catalog.validarSauceLabs();
        if (!estoyEnSauceLabs)
            throw new AssertionError("Error: No se encuentra en la pantalla inicial de SauceLabs");
        System.out.println("Estoy en la aplicación de SauceLabs");
    }

    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        // Se obtiene la cantida de productos cargados en pantalla
        int cantidad = catalog.obtenerCantidadProductosCargados();

        // Se imprime la cantidad obtenida para que quede registro de ella
        System.out.println("Productos cargados en la galería: " + cantidad);

        // Se valida que haya por lo menos 1 producto cargado en pantalla
        Assert.assertTrue("Error: La galería cargó vacía, no se encontraron productos", cantidad > 0);
    }

    public void agregoDelSiguienteProducto(int unidades, String producto) {
        // Se selecciona el producto gracias al scroll de UIAutomator
        catalog.seleccionarProducto(producto);

        // Se valida que se haya entrado a la pantalla del producto ingresado
        String productoEnDetalle = productDetail.obtenerNombreProducto();
        Assert.assertEquals("Error: No se abrió la pantalla de detalle del producto correcto", producto, productoEnDetalle);

        System.out.println("Se validó que estamos en la pantalla de detalles del producto " + productoEnDetalle);

        System.out.println("Intentando agregar " + unidades + " unidades del producto: " + producto);

        // Se coloca la cantidad deseada del producto y se añade al carrito
        productDetail.agregarCantidadYComprar(unidades);
    }

    public void validoElCarritoDeCompraActualiceCorrectamente() {
        // Se va hasta el carrito de compras
        productDetail.irAlCarrito();

        // Se toman los valores calculados en CartScreen
        BigDecimal totalEsperado = cartScreen.obtenerPrecioTotalEsperado();
        BigDecimal totalMostrado = cartScreen.obtenerPrecioTotalMostrado();

        System.out.println("Total (calculado): $" + totalEsperado);
        System.out.println("Total mostrado en pantalla: $" + totalMostrado);

        // Se valida que el cálculo corresponda con el valor mostrado en la app
        Assert.assertEquals("Error: El total del carrito no coincide con el cálculo matemático.", totalEsperado, totalMostrado);

        System.out.println("El carrito actualizó el precio correctamente");
    }
}
