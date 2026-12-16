# language: es
Característica: Sesión del juego

  Escenario: Muestra versiones y termina cuando no se quiere revancha
    Dado una sesión con elección de versión 1 y sin revancha
    Cuando se ejecuta la sesión
    Entonces la vista mostró las versiones
    Y la vista pidió la elección de versión
    Y la vista pidió la revancha

  Escenario: Reintenta ante una versión inválida
    Dado una sesión con elecciones de versión 99 y 1 y sin revancha
    Cuando se ejecuta la sesión
    Entonces la vista mostró un error
    Y la vista pidió la elección de versión 2 veces
