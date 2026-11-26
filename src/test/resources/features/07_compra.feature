@SuiteWeb @F07
Feature: Validar compra simulada y campos obligatorios
  Background:
    Given el usuario esta en la pagina de inicio
    And agrega desde el catalogo "Samsung galaxy s6" de la categoria "Phones"
    When abre el carrito
    Then el carrito contiene exactamente "Samsung galaxy s6=360" y el total es 360
  @Positivo
  Scenario: Completar una compra con datos ficticios
    When completa la compra con nombre "Cliente QA" y tarjeta ficticia "0000000000000000"
    Then la confirmacion de compra muestra a "Cliente QA" y el importe 360
  @Negativo
  Scenario Outline: Rechazar compra sin campo obligatorio
    When intenta comprar con nombre "<nombre>" y tarjeta ficticia "<tarjeta>"
    Then se muestra la alerta "Please fill out Name and Creditcard"
    And el formulario de compra sigue abierto
    Examples:
      | nombre | tarjeta |
      | | 0000000000000000 |
      | Cliente QA | |
