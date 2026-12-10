# language: es
Característica: Versiones del juego

  Esquema del escenario: La flota que ubica cada jugador depende de la versión
    Dado que se juega la versión <version>
    Entonces la flota a ubicar es "<flota>"

    Ejemplos:
      | version | flota                                  |
      | 1       | Barco, Barco, Barco, Barco, Barco      |
      | 2       | Submarino, Crucero, Capital            |
      | 3       | Submarino, Submarino, Crucero, Crucero, Capital            |

  Esquema del escenario: La versión 4 permite elegir cualquier tipo de la flota
    Dado que se juega la versión 4 buscando el tipo "<tipo>"
    Entonces la flota a ubicar es "Submarino, Crucero, Capital"

    Ejemplos:
      | tipo      |
      | Submarino |
      | Crucero   |
      | Capital   |

  Escenario: La versión 4 rechaza un tipo que no está en la flota
    Dado que se juega la versión 4 buscando el tipo "Barco"
    Entonces la versión es rechazada
