@SuiteWeb @F02 @Negativo
Feature: Rechazar credenciales incorrectas
  Background:
    Given el usuario esta en la pagina de inicio
  Scenario: Rechazar contrasena incorrecta
    Given dispone de una cuenta propia de tipo "negativo"
    And comprueba que su cuenta permite iniciar sesion
    When intenta iniciar sesion con contrasena incorrecta
    Then se muestra la alerta "Wrong password"
    And el usuario permanece sin sesion iniciada
  Scenario: Rechazar usuario inexistente
    When intenta iniciar sesion con un usuario inexistente
    Then se muestra la alerta "User does not exist"
    And el usuario permanece sin sesion iniciada
  Scenario: Rechazar usuario vacio
    When intenta iniciar sesion sin nombre de usuario
    Then se muestra la alerta "Please fill out Username and Password"
    And el usuario permanece sin sesion iniciada
