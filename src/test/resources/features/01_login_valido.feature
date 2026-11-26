@SuiteWeb @F01 @Positivo
Feature: Iniciar sesion con credenciales validas
  Background:
    Given el usuario esta en la pagina de inicio
  Scenario Outline: Autenticar una cuenta de prueba independiente
    Given dispone de una cuenta propia de tipo "<tipo>"
    When inicia sesion con su cuenta
    Then se muestra el saludo de su cuenta
    Examples:
      | tipo |
      | cliente |
      | comprador |
