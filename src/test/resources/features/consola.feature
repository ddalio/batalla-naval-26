# language: es
Característica: Vista de consola

  Escenario: Muestra las versiones y lee la elección
    Dada una vista de consola con entrada "2"
    Cuando la vista muestra las versiones "V1, V2"
    Y la vista lee la elección de versión
    Entonces la elección de versión es 2
    Y la salida contiene "Elige la version:"
    Y la salida contiene "1. V1"
    Y la salida contiene "2. V2"

  Escenario: Muestra el pedido de revancha y lee la respuesta
    Dada una vista de consola con entrada "s"
    Cuando la vista muestra el pedido de revancha
    Y la vista lee la elección de revancha
    Entonces la elección de revancha es afirmativa
    Y la salida contiene "Jugar otra vez? (s/n): "

  Escenario: Rechaza la revancha cuando la respuesta no es afirmativa
    Dada una vista de consola con entrada "n"
    Cuando la vista lee la elección de revancha
    Entonces la elección de revancha es negativa

  Escenario: Muestra un error ante un disparo inválido
    Dado un controlador de consola de la versión 1
    Cuando el controlador de consola recibe un disparo en la fila 9, columna 9
    Entonces la salida contiene "Error:"

  Escenario: Muestra el ganador al hundir la flota
    Dado un controlador de consola de la versión 1
    Y el Jugador 2 tiene un Barco en consola en la fila 4, columna 3
    Cuando el controlador de consola recibe un disparo en la fila 4, columna 3
    Entonces la salida contiene "Gano Jugador 1"

  Escenario: Juega una partida completa por consola
    Dado un controlador de consola de la versión 1 con entrada completa
    Cuando se juega la partida por consola
    Entonces la salida contiene "ubica Barco (largo 1)"
    Y la salida contiene "Turno de Jugador 1"
    Y la salida contiene "R2"
    Y la salida contiene "Gano Jugador 1"

  Escenario: Tolera entradas inválidas al leer datos
    Dada una vista de consola con entrada "x\n-1\n3\nZ\nH"
    Cuando la vista lee una coordenada
    Y la vista lee una orientación
    Entonces la coordenada leída es 3
    Y la orientación leída es horizontal
    Y la salida contiene "Entrada invalida"
    Y la salida contiene "La coordenada no puede ser negativa."
    Y la salida contiene "Orientacion invalida"
