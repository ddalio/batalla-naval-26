# language: es
Característica: Juego Batalla Naval

  Escenario: Gana hundiendo el último barco enemigo
    Dado el tablero del juego comienza en el estado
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
      -- -- -- -- -- -- --
      -- R1 -- -- -- -- --
      -- -- -- -- -- -- --
      -- -- -- -- -- -- --
      -- -- -- XX -- -- --
      -- -- -- -- -- -- --
      """
