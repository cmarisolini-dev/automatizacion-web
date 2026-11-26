@SuiteWeb @F05 @Positivo
Feature: Agregar productos al carrito
  Background:
    Given el usuario esta en la pagina de inicio
  Scenario Outline: Agregar un producto y comprobar el importe
    When selecciona la categoria "<categoria>"
    And abre el producto "<producto>"
    And agrega el producto al carrito
    Then se muestra la alerta "Product added"
    When abre el carrito
    Then el carrito contiene exactamente "<producto>=<precio>" y el total es <precio>
    Examples:
      | categoria | producto | precio |
      | Phones | Samsung galaxy s6 | 360 |
      | Laptops | Sony vaio i5 | 790 |
      | Monitors | Apple monitor 24 | 400 |
