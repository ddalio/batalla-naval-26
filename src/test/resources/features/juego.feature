# language: es
Característica: Juego Batalla Naval

  # ---------------------------------------------------------------
  # Versión 1: barcos de un casillero, gana quien hunde toda la flota
  # ---------------------------------------------------------------

  Escenario: Gana hundiendo el último barco enemigo
    Dado que se juega la versión 1
    Y el tablero del juego comienza en el estado
      """
      -- -- -- -- -- -- --
      -- R1 -- -- -- -- --
      -- -- -- -- -- -- --
      -- -- -- -- -- -- --
      -- -- -- R2 -- -- --
      -- -- -- -- -- -- --
      """
    Cuando el Jugador 1 dispara en la fila 4, columna 3
    Entonces el juego termina y el Jugador 1 es el ganador
    Y el estado del tablero es
      """
          0  1  2  3  4  5  6
       0 -- -- -- -- -- -- --
       1 -- R1 -- -- -- -- --
       2 -- -- -- -- -- -- --
       3 -- -- -- -- -- -- --
       4 -- -- -- XX -- -- --
       5 -- -- -- -- -- -- --
      """

  Escenario: Un impacto que no termina el juego da turno extra
    Dado el tablero del juego comienza en el estado
      """
      -- -- -- --
      R2 -- R2 --
      -- R1 -- --
      """
    Cuando el Jugador 1 dispara en la fila 1, columna 0
    Entonces el resultado del disparo es hundido
    Y el juego no termina
    Y es el turno del Jugador 1
    Y el estado del tablero es
      """
          0  1  2  3
       0 -- -- -- --
       1 XX -- R2 --
       2 -- R1 -- --
      """

  @P09 @B-PWC-2 @B-PWC-5 @B-PWC-9
  Escenario: Un impacto que no hunde deja el juego en curso
    Dado el tablero del juego comienza en el estado
      """
      C2 C2 C2 --
      -- -- R1 --
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el resultado del disparo es impacto
    Y el juego no termina
    Y es el turno del Jugador 1

  @B-PWC-1 @B-PWC-4 @B-PWC-8
  Escenario: Disparar al agua pasa el turno y no deja marca
    Dado el tablero del juego comienza en el estado
      """
      -- -- -- --
      R2 -- R2 --
      -- R1 -- --
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el resultado del disparo es agua
    Y el juego no termina
    Y es el turno del Jugador 2
    Y el estado del tablero es
      """
          0  1  2  3
       0 -- -- -- --
       1 R2 -- R2 --
       2 -- R1 -- --
      """

  Escenario: El segundo jugador también puede ganar
    Dado el tablero del juego comienza en el estado
      """
      -- -- -- --
      R2 -- R2 --
      -- R1 -- --
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Y el Jugador 2 dispara en la fila 2, columna 1
    Entonces el juego termina y el Jugador 2 es el ganador

  # ---------------------------------------------------------------
  # Disparos inválidos
  # ---------------------------------------------------------------

  Escenario: No se puede disparar a un barco propio
    Dado el tablero del juego comienza en el estado
      """
      -- -- -- --
      R2 -- R2 --
      -- R1 -- --
      """
    Cuando el Jugador 1 dispara en la fila 2, columna 1
    Entonces el disparo es rechazado
    Y es el turno del Jugador 1
    Y el estado del tablero es
      """
          0  1  2  3
       0 -- -- -- --
       1 R2 -- R2 --
       2 -- R1 -- --
      """

  Escenario: No se puede disparar fuera del tablero
    Dado el tablero del juego comienza en el estado
      """
      C2 C2 C2 --
      -- -- -- R1
      """
    Cuando el Jugador 1 dispara en la fila 5, columna 5
    Entonces el disparo es rechazado
    Y es el turno del Jugador 1

  Escenario: No se puede disparar dos veces a una posición ya impactada
    Dado el tablero del juego comienza en el estado
      """
      C2 C2 C2 --
      -- -- -- R1
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el resultado del disparo es impacto
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el disparo es rechazado
    Y es el turno del Jugador 1
    Y el estado del tablero es
      """
          0  1  2  3
       0 XX C2 C2 --
       1 -- -- -- R1
      """

  # ---------------------------------------------------------------
  # Barcos de varias celdas
  # ---------------------------------------------------------------

  Escenario: Un barco de varias celdas se hunde con su última celda
    Dado el tablero del juego comienza en el estado
      """
      C2 C2 C2 --
      -- -- -- R1
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 0    | 0       |
      | 0    | 1       |
      | 0    | 2       |
    Entonces el resultado del disparo es hundido
    Y el juego termina y el Jugador 1 es el ganador
    Y el estado del tablero es
      """
          0  1  2  3
       0 XX XX XX --
       1 -- -- -- R1
      """

  Escenario: Un barco vertical se hunde con su última celda
    Dado el tablero del juego comienza en el estado
      """
      -- -- C2
      -- -- C2
      R1 -- C2
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 0    | 2       |
      | 1    | 2       |
      | 2    | 2       |
    Entonces el resultado del disparo es hundido
    Y el juego termina y el Jugador 1 es el ganador

  # ---------------------------------------------------------------
  # Versión 2: termina al hundir el Capital
  # ---------------------------------------------------------------

  Escenario: Hundir un barco que no es el Capital no termina el juego
    Dado que se juega la versión 2
    Y el tablero del juego comienza en el estado
      """
      K2 K2 K2 K2 K2 --
      -- R2 -- -- -- R1
      """
    Cuando el Jugador 1 dispara en la fila 1, columna 1
    Entonces el resultado del disparo es hundido
    Y el juego no termina
    Y es el turno del Jugador 1

  Escenario: Hundir el Capital termina el juego aunque queden barcos a flote
    Dado que se juega la versión 2
    Y el tablero del juego comienza en el estado
      """
      K2 K2 K2 K2 K2 --
      -- R2 -- -- -- R1
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 0    | 0       |
      | 0    | 1       |
      | 0    | 2       |
      | 0    | 3       |
      | 0    | 4       |
    Entonces el juego termina y el Jugador 1 es el ganador
    Y el estado del tablero es
      """
          0  1  2  3  4  5
       0 XX XX XX XX XX --
       1 -- R2 -- -- -- R1
      """

  # ---------------------------------------------------------------
  # Versión 3: termina al hundir la flota o el Capital
  # ---------------------------------------------------------------

  Escenario: Hundir toda la flota termina el juego aunque no haya Capital
    Dado que se juega la versión 3
    Y el tablero del juego comienza en el estado
      """
      R2 -- --
      -- -- R1
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el juego termina y el Jugador 1 es el ganador

  Escenario: Hundir el Capital termina el juego aunque queden barcos a flote
    Dado que se juega la versión 3
    Y el tablero del juego comienza en el estado
      """
      K2 K2 K2 K2 K2 --
      -- R2 -- -- -- R1
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 0    | 0       |
      | 0    | 1       |
      | 0    | 2       |
      | 0    | 3       |
      | 0    | 4       |
    Entonces el juego termina y el Jugador 1 es el ganador

  Escenario: Si quedan barcos y el Capital sigue a flote, el juego continúa
    Dado que se juega la versión 3
    Y el tablero del juego comienza en el estado
      """
      K2 K2 K2 K2 K2 --
      -- R2 -- -- -- R1
      """
    Cuando el Jugador 1 dispara en la fila 1, columna 1
    Entonces el resultado del disparo es hundido
    Y el juego no termina

  # ---------------------------------------------------------------
  # Versión 4: termina al hundir todos los barcos de un tipo
  # ---------------------------------------------------------------

  Escenario: Hundir todos los barcos de un tipo termina el juego
    Dado que se juega la versión 4
    Y el tablero del juego comienza en el estado
      """
      C2 C2 C2 -- -- --
      -- R2 -- -- -- R1
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 0    | 0       |
      | 0    | 1       |
      | 0    | 2       |
    Entonces el juego termina y el Jugador 1 es el ganador
    Y el estado del tablero es
      """
          0  1  2  3  4  5
       0 XX XX XX -- -- --
       1 -- R2 -- -- -- R1
      """

  Escenario: Hundir un barco de un tipo que aún tiene otros a flote no termina el juego
    Dado que se juega la versión 4
    Y el tablero del juego comienza en el estado
      """
      C2 C2 C2 -- -- --
      S2 S2 S2 S2 -- R1
      """
    Cuando el Jugador 1 dispara en las posiciones
      | fila | columna |
      | 1    | 0       |
      | 1    | 1       |
    Entonces el resultado del disparo es hundido
    Y el juego no termina
