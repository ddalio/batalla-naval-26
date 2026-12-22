# language: es
# Partición del espacio de entradas: Disparo válido (PWC).
# Funcionalidad bajo prueba: Game.shoot(Position) cuando el disparo es válido.
# Referencia: docs/particionado.md (sección "Disparo válido (PWC)").
#
# Características y bloques:
#   X = resultado del disparo: agua | impacto (no hunde) | hundido
#   Y = turno luego del disparo: mismo jugador | oponente
#   Z = fin de la partida: continúa | termina
#
# Restricciones (combinaciones inválidas, no se testean):
#   - agua => oponente y continúa (no puede conservar turno ni terminar)
#   - impacto => mismo y continúa (no hunde, no puede terminar)
#   - hundido => mismo jugador (nunca pasa el turno); Z depende de la versión/regla
Característica: Partición de disparos válidos (PWC)

  # B-PWC-1 (agua, oponente), B-PWC-4 (agua, continúa), B-PWC-8 (oponente, continúa)
  # Caso: dispara al agua; cambia el turno y la partida sigue.
  @B-PWC-1 @B-PWC-4 @B-PWC-8
  Escenario: Agua pasa el turno y el juego continúa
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

  # B-PWC-2 (impacto, mismo), B-PWC-5 (impacto, continúa), B-PWC-9 (mismo, continúa)
  # Caso: impacto que no hunde; conserva el turno y la partida sigue.
  @P09 @B-PWC-2 @B-PWC-5 @B-PWC-9
  Escenario: Impacto que no hunde conserva el turno y el juego continúa
    Dado el tablero del juego comienza en el estado
      """
      C2 C2 C2 --
      -- -- R1 --
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el resultado del disparo es impacto
    Y el juego no termina
    Y es el turno del Jugador 1

  # B-PWC-3 (hundido, mismo), B-PWC-6 (hundido, continúa), B-PWC-9 (mismo, continúa)
  # Caso: hunde un barco pero quedan barcos enemigos; conserva turno y la partida sigue.
  @B-PWC-3 @B-PWC-6 @B-PWC-9
  Escenario: Hundido que no termina conserva el turno y el juego continúa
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

  # B-PWC-7 (hundido, termina), B-PWC-10 (mismo, termina)
  # Caso: hunde el último barco enemigo; la partida termina y gana quien disparó.
  @B-PWC-7 @B-PWC-10
  Escenario: Hundido que termina la partida da la victoria al tirador
    Dado el tablero del juego comienza en el estado
      """
      R2 --
      -- R1
      """
    Cuando el Jugador 1 dispara en la fila 0, columna 0
    Entonces el resultado del disparo es hundido
    Y el juego termina y el Jugador 1 es el ganador
    Y es el turno del Jugador 1
