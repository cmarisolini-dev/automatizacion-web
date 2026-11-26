@SuiteWeb @F06 @Positivo
Feature: Eliminar productos del carrito
  Background:
    Given el usuario esta en la pagina de inicio
  Scenario: Eliminar el unico producto
    Given agrega desde el catalogo "Samsung galaxy s6" de la categoria "Phones"
    When abre el carrito
    Then el carrito contiene exactamente "Samsung galaxy s6=360" y el total es 360
    When elimina del carrito el producto "Samsung galaxy s6"
    Then el carrito contiene exactamente "" y el total es 0
  Scenario: Eliminar un producto y conservar el otro
    Given agrega desde el catalogo "Samsung galaxy s6" de la categoria "Phones"
    And agrega desde el catalogo "Sony vaio i5" de la categoria "Laptops"
    When abre el carrito
    Then el carrito contiene exactamente "Samsung galaxy s6=360;Sony vaio i5=790" y el total es 1150
    When elimina del carrito el producto "Samsung galaxy s6"
    Then el carrito contiene exactamente "Sony vaio i5=790" y el total es 790
