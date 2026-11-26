@SuiteWeb @F04 @Positivo
Feature: Visualizar detalle de productos
  Background:
    Given el usuario esta en la pagina de inicio
  Scenario Outline: Verificar nombre precio descripcion e imagen
    When selecciona la categoria "<categoria>"
    And abre el producto "<producto>"
    Then el detalle muestra "<producto>" con precio <precio> descripcion e imagen
    Examples:
      | categoria | producto | precio |
      | Phones | Samsung galaxy s6 | 360 |
      | Laptops | Sony vaio i5 | 790 |
      | Monitors | Apple monitor 24 | 400 |
