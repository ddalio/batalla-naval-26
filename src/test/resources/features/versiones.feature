# language: es
Característica: Versiones del juego

  Esquema del escenario: La flota que ubica cada jugador depende de la versión
    Dado que se juega la versión <version>
    Entonces la flota a ubicar es "<flota>"

    Ejemplos:
      | version | flota                                                |
      | 1       | Barco, Barco, Barco, Barco, Barco                    |
      | 2       | Barco, Barco, Submarino, Capital                     |
      | 3       | Barco, Crucero, Submarino, Capital                   |
      | 4       | Barco, Barco, Crucero, Crucero, Submarino, Submarino |
