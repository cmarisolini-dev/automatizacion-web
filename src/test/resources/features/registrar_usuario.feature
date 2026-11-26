Feature: Registrar un usuario (referencia de clase)
  @RegistrarUsuario @ReferenciaDocente
  Scenario Outline: Registrar de manera exitosa a un usuario con credenciales validas
    Given el usuario esta en la pagina de inicio
    And selecciona el boton de registro
    And ingresa un nombre de usuario "<username>" y contrasenia "<password>"
    When selecciona el boton registrar
    Then se realiza el registro de manera exitosa
    Examples:
      | username | password |
      | clase | DemoQa2026! |
