@SuiteWeb @F08 @Positivo
Feature: Cerrar sesion de usuario
  Scenario: Recuperar la navegacion de invitado
    Given el usuario esta en la pagina de inicio
    And dispone de una cuenta propia de tipo "logout"
    And inicia sesion con su cuenta
    Then se muestra el saludo de su cuenta
    When cierra la sesion
    Then el usuario permanece sin sesion iniciada
