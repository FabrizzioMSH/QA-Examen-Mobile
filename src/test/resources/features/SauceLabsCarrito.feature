# language: es
@testfeature
Característica: Pruebas de Regresion SauceLabs

  @test
  Esquema del escenario: Funcionalidad del Carrito de Compras
  Dado que estoy en la aplicación de SauceLabs
  Y valido que carguen correctamente los productos en la galeria
  Cuando agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
  Entonces valido el carrito de compra actualice correctamente
  Ejemplos:
    | PRODUCTO                  | UNIDADES            |
    | Sauce Labs Backpack       | 1                   |
    | Sauce Labs Bolt - T-Shirt | 1                   |
    | Sauce Labs Bike Light     | 2                   |