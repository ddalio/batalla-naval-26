# language: es
Característica: Ubicación de barcos

  @P02 @E-BCC-2
  Escenario: No se puede ubicar un Crucero horizontal fuera del tablero
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila -1, columna 0
    Entonces la ubicación es rechazada por una posición inválida

  @P03 @E-BCC-3
  Escenario: No se puede ubicar un Crucero horizontal sobre una celda ocupada
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Y el Jugador 1 ubicó un Crucero horizontal en la fila 1, columna 1
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es rechazada por una posición inválida
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- C1 C1 C1 -- -- --
       2 -- -- -- -- -- -- --
       3 -- -- -- -- -- -- --
       4 -- -- -- -- -- -- --
       5 -- -- -- -- -- -- --
      """

  @P04 @E-BCC-1
  Escenario: No se puede ubicar un barco para un jugador ajeno
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Cuando el Jugador 3 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es rechazada porque el jugador no participa

  @P05 @E-BCC-4
  Escenario: Un Crucero vertical se puede ubicar en celdas libres
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Cuando el Jugador 1 intenta ubicar un Crucero vertical en la fila 1, columna 1
    Entonces la ubicación es aceptada
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- C1 -- -- -- -- --
       2 -- C1 -- -- -- -- --
       3 -- C1 -- -- -- -- --
       4 -- -- -- -- -- -- --
       5 -- -- -- -- -- -- --
      """

  @P06 @E-BCC-0
  Escenario: Un Crucero horizontal se puede ubicar en celdas libres
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es aceptada
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- C1 C1 C1 -- -- --
       2 -- -- -- -- -- -- --
       3 -- -- -- -- -- -- --
       4 -- -- -- -- -- -- --
       5 -- -- -- -- -- -- --
      """

  @P07 @E-BCC-6
  Escenario: Un Capital horizontal se puede ubicar en celdas libres
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Cuando el Jugador 1 intenta ubicar un Capital horizontal en la fila 1, columna 1
    Entonces la ubicación es aceptada
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- K1 K1 K1 K1 K1 --
       2 -- -- -- -- -- -- --
       3 -- -- -- -- -- -- --
       4 -- -- -- -- -- -- --
       5 -- -- -- -- -- -- --
      """

  @P08 @E-BCC-7
  Escenario: No se puede ubicar un barco después del primer disparo
    Dado un tablero de 6 filas y 7 columnas para la versión 2
    Y el Jugador 1 dispara en la fila 0, columna 0
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es rechazada porque el juego ya comenzó
