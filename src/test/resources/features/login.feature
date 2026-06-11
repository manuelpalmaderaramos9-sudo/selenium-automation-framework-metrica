# language: es

Característica: Login functionality

  @login_exitoso @happyPath @regresion
  Escenario: Login exitoso
    Dado el usuario abre la pagina de login
    Cuando ingresa usuario valido
    Entonces el login debe ser exitoso

  @login_invalido @unhappy @regresion
  Escenario: Login invalido
    Dado el usuario abre la pagina de login
    Cuando ingresa usuario invalido
    Entonces debe mostrar mensaje de error