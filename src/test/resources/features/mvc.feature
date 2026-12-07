# language: es
Característica: Integración MVC

  Escenario: Una partida completa a través del controlador
    Dado un controlador de la versión 1
    Y el Jugador 2 tiene un Barco en la fila 4, columna 3
    Cuando el controlador recibe un disparo en la fila 4, columna 3
    Entonces la vista muestra el ganador "Jugador 1"

  Escenario: Un disparo inválido avisa a la vista
    Dado un controlador de la versión 1
    Cuando el controlador recibe un disparo en la fila 9, columna 9
    Entonces la vista muestra un error
