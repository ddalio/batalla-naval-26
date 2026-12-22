# language: es
# Partición del espacio de entradas: Ubicación de barcos (BCC).
# Funcionalidad bajo prueba: Game.placeShip(...) / ubicación antes de disparar.
# Referencia: docs/particionado.md (sección "Ubicación de barcos (BCC)").
#
# Características y bloques (base marcada con *):
#   E1 jugador: participa* | no participa
#   E2 posición: dentro del tablero* | fuera del tablero
#   E3 celdas: libres* | ocupadas por otro barco
#   E4 orientación: horizontal* | vertical
#   E5 tipo/largo: Crucero (3)* | Barco (1) | Capital (5)
#   E6 momento: antes del primer disparo* | después del primer disparo
#
# Base BCC (E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1): jugador participa, dentro, libres, horizontal, Crucero, antes del disparo.
Característica: Partición de ubicación de barcos (BCC)

  # E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1: caso base, sin cambios respecto de la base.
  @P06 @E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1
  Escenario: Base - Crucero horizontal en celdas libres antes del primer disparo
    Dado un tablero de 6 filas y 7 columnas para la versión 3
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

  # E-BCC-E1b2: cambia E1 (jugador) de "participa" a "no participa".
  @P04 @E-BCC-E1b2
  Escenario: Jugador que no participa no puede ubicar barcos
    Dado un tablero de 6 filas y 7 columnas para la versión 3
    Cuando el Jugador 3 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es rechazada porque el jugador no participa

  # E-BCC-E2b2: cambia E2 (posición) de "dentro del tablero" a "fuera del tablero".
  @P02 @E-BCC-E2b2
  Escenario: No se puede ubicar un Crucero horizontal fuera del tablero
    Dado un tablero de 6 filas y 7 columnas para la versión 3
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila -1, columna 0
    Entonces la ubicación es rechazada por una posición inválida

  # E-BCC-E3b2: cambia E3 (celdas) de "libres" a "ocupadas por otro barco".
  @P03 @E-BCC-E3b2
  Escenario: No se puede ubicar un Crucero horizontal sobre una celda ocupada
    Dado un tablero de 6 filas y 7 columnas para la versión 3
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

  # E-BCC-E4b2: cambia E4 (orientación) de "horizontal" a "vertical".
  @P05 @E-BCC-E4b2
  Escenario: Un Crucero vertical se puede ubicar en celdas libres
    Dado un tablero de 6 filas y 7 columnas para la versión 3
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

  # E-BCC-E5b2: cambia E5 (tipo/largo) de "Crucero (3)" a "Barco (1)".
  @P10 @E-BCC-E5b2
  Escenario: Un Barco horizontal se puede ubicar en celdas libres
    Dado un tablero de 6 filas y 7 columnas para la versión 1
    Cuando el Jugador 1 intenta ubicar un Barco horizontal en la fila 1, columna 1
    Entonces la ubicación es aceptada
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- R1 -- -- -- -- --
       2 -- -- -- -- -- -- --
       3 -- -- -- -- -- -- --
       4 -- -- -- -- -- -- --
       5 -- -- -- -- -- -- --
      """

  # E-BCC-E5b3: cambia E5 (tipo/largo) de "Crucero (3)" a "Capital (5)".
  @P07 @E-BCC-E5b3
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

  # E-BCC-E6b2: cambia E6 (momento) de "antes del primer disparo" a "después del primer disparo".
  @P08 @E-BCC-E6b2
  Escenario: No se puede ubicar un barco después del primer disparo
    Dado un tablero de 6 filas y 7 columnas para la versión 3
    Y el Jugador 1 dispara en la fila 0, columna 0
    Cuando el Jugador 1 intenta ubicar un Crucero horizontal en la fila 1, columna 1
    Entonces la ubicación es rechazada porque el juego ya comenzó
