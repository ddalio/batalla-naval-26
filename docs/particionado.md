# Ejercicio 3: particionado del espacio de entradas

Este documento cubre el ejercicio 3 del enunciado con dos particionados que se
implementan como tests BDD:

- **Funcionalidad Disparos**: disparo válido, cubierto con **PWC**.
- **Funcionalidad Ubicación de Barcos**: ubicación de barcos, cubierto con **BCC**.

Los requisitos irrealizables se describen por separado al final.

## Convenciones

- **Existente**: el requisito está cubierto por un escenario BDD del proyecto.
- Sxx: escenario de `src/test/resources/features/juego.feature`.
- Pxx: escenario de `src/test/resources/features/ubicacion.feature`, salvo P09,
  que está en `juego.feature`.

Inventario de tests BDD relevantes:

| ID | Archivo | Escenario / ejemplo |
| --- | --- | --- |
| S01 | juego.feature | Gana hundiendo el último barco enemigo |
| S02 | juego.feature | Un impacto que no termina el juego da turno extra |
| S03 | juego.feature | Disparar al agua pasa el turno y no deja marca |
| S04 | juego.feature | El segundo jugador también puede ganar |
| S05 | juego.feature | No se puede disparar a un barco propio |
| S06 | juego.feature | No se puede disparar fuera del tablero |
| S07 | juego.feature | No se puede disparar dos veces a una posición ya impactada |
| S08 | juego.feature | Un barco de varias celdas se hunde con su última celda |
| S09 | juego.feature | Un barco vertical se hunde con su última celda |
| S10 | juego.feature | Hundir un barco que no es el Capital no termina el juego |
| S11 | juego.feature | Hundir el Capital termina el juego aunque queden barcos a flote (v2) |
| S12 | juego.feature | Hundir toda la flota termina el juego aunque no haya Capital (v3) |
| S13 | juego.feature | Hundir el Capital termina el juego aunque queden barcos a flote (v3) |
| S14 | juego.feature | Si quedan barcos y el Capital sigue a flote, el juego continúa (v3) |
| S15 | juego.feature | Hundir todos los barcos del tipo elegido termina el juego (v4) |
| S16 | juego.feature | Hundir un tipo distinto al elegido no termina el juego (v4) |
| M01 | mvc.feature | Una partida completa a través del controlador |
| P02 | ubicacion.feature | No se puede ubicar un Crucero horizontal fuera del tablero |
| P03 | ubicacion.feature | No se puede ubicar un Crucero horizontal sobre una celda ocupada |
| P04 | ubicacion.feature | No se puede ubicar un barco para un jugador ajeno |
| P05 | ubicacion.feature | Un Crucero vertical se puede ubicar en celdas libres |
| P06 | ubicacion.feature | Un Crucero horizontal se puede ubicar en celdas libres |
| P07 | ubicacion.feature | Un Capital horizontal se puede ubicar en celdas libres |
| P08 | ubicacion.feature | No se puede ubicar un barco después del primer disparo |
| P09 | juego.feature | Un impacto que no hunde deja el juego en curso |

---

## Disparo válido (PWC)

Funcionalidad: `Game.shoot(Position)` con un disparo válido. Se modela el
resultado observable del disparo, el turno y el fin de la partida.

| Característica | b1 | b2 | b3 |
| --- | --- | --- | --- |
| X: resultado del disparo | agua | impacto (no hunde) | hundido |
| Y: turno luego del disparo | mismo jugador | oponente | — |
| Z: fin de la partida | continúa | termina | — |

Restricciones entre bloques:

- `X = agua` implica `Y = oponente` y `Z = continúa`.
- `X = impacto` implica `Y = mismo` y `Z = continúa` (un impacto que no hunde no
  puede cumplir un criterio de terminación).
- `X = hundido` implica `Y = mismo`; `Z` depende del criterio de la versión.

Requisitos PWC (todos los pares de bloques de características distintas):

| Requisito | Par cubierto | Test BDD | Estado |
| --- | --- | --- | --- |
| B-PWC-1 | (agua, oponente) | S03 | Existente |
| B-PWC-2 | (impacto, mismo) | S07, P09 | Existente |
| B-PWC-3 | (hundido, mismo) | S02, S10 | Existente |
| B-PWC-4 | (agua, continúa) | S03 (afirma "el juego no termina") | Existente |
| B-PWC-5 | (impacto, continúa) | P09 | Existente |
| B-PWC-6 | (hundido, continúa) | S02, S10, S14, S16 | Existente |
| B-PWC-7 | (hundido, termina) | S01, S08, S11, S12, S13, S15 | Existente |
| B-PWC-8 | (oponente, continúa) | S03 | Existente |
| B-PWC-9 | (mismo, continúa) | S02, S07, S10, S14, S16, P09 | Existente |
| B-PWC-10 | (mismo, termina) | S01, S08, S11, S12, S13, S15 | Existente |

Conclusión: **PWC queda cubierto al 100%** por los tests existentes y P09.

---

## Ubicación de barcos (BCC)

Funcionalidad: `Game.placeShip(...)` / `GameController.placeShip(...)`. Se usa
BCC porque el caso normal (barco dentro del tablero, en celdas libres, antes del
primer disparo) es el escenario base y los demás casos se obtienen cambiando una
sola característica. La base usa un Crucero horizontal para que la orientación
sea observable (un barco de largo 1 no distingue horizontal de vertical).

| Característica | b1 (base) | b2 | b3 |
| --- | --- | --- | --- |
| E1: jugador | participa de la partida | no participa | — |
| E2: posición | dentro del tablero | fuera del tablero | — |
| E3: celdas | libres | ocupadas por otro barco | — |
| E4: orientación | horizontal | vertical | — |
| E5: tipo / largo | Crucero (3) | Barco (1) | Capital (5) |
| E6: momento | antes del primer disparo | después del primer disparo | — |

Base: `E1 = participa`, `E2 = dentro`, `E3 = libres`, `E4 = horizontal`,
`E5 = Crucero`, `E6 = antes del primer disparo`.

Requisitos BCC (`1 + Σ(Bi - 1) = 1 + 1 + 1 + 1 + 1 + 2 + 1 = 8`):

| Requisito | Cambio respecto de la base | Resultado esperado | Test BDD | Estado |
| --- | --- | --- | --- | --- |
| E-BCC-0 | ninguno (base, Crucero horizontal) | ubicación válida | P06 | Existente |
| E-BCC-1 | jugador ajeno | `IllegalArgumentException` | P04 | Existente |
| E-BCC-2 | fuera del tablero | `InvalidPlacementException` | P02 | Existente |
| E-BCC-3 | celdas ocupadas | `InvalidPlacementException` | P03 | Existente |
| E-BCC-4 | orientación vertical (Crucero vertical) | ubicación válida de largo 3 | P05 | Existente |
| E-BCC-5 | tipo Barco (horizontal) | ubicación válida de largo 1 | M01 | Existente |
| E-BCC-6 | tipo Capital (horizontal) | ubicación válida de largo 5 | P07 | Existente |
| E-BCC-7 | después del primer disparo | `IllegalStateException` | P08 | Existente |

Los escenarios S08, S09 y S11 también ejercitan orientación y largo al construir
el tablero con `BoardParser`, pero los requisitos BCC de `Game.placeShip` quedan
cubiertos por P02–P08.

---

## Requisitos de test irrealizables

Los siguientes requisitos no son realizables por las precondiciones o por la
semántica del juego; no deben agregarse como escenarios válidos:

1. **Agua que conserva el turno**: `Game.shoot` siempre pasa el turno con
   `ShotResult.WATER`.
2. **Agua que termina la partida**: el agua no modifica barcos ni flotas, por lo
   que no puede cumplir un criterio de terminación.
3. **Impacto que no hunde y termina la partida**: para que un criterio se cumpla
   el barco objetivo debe estar hundido; un `HIT` deja al menos una celda del
   barco sin impactar.
4. **Hundimiento que pasa el turno**: un `SUNK` conserva el turno del jugador.
5. **Disparo válido a un barco propio**: por definición se rechaza con
   `InvalidShotException`.
6. **Disparo a una celda ya impactada**: se rechaza con
   `InvalidShotException`; no produce un nuevo resultado.
7. **Disparo que cambia el turno o el tablero cuando es rechazado**: los
   rechazos no modifican el estado del juego.
8. **Ubicar barcos después del primer disparo**: `Game.placeShip` lo rechaza;
   no existe una partida válida que lo permita.

---

## Tests BDD implementados

| ID | Requisito | Escenario | Archivo |
| --- | --- | --- | --- |
| S03 | B-PWC-1, B-PWC-4, B-PWC-8 | Disparar al agua pasa el turno, no deja marca y el juego continúa | `juego.feature` |
| P09 | B-PWC-2, B-PWC-5, B-PWC-9 | Un impacto que no hunde deja el juego en curso | `juego.feature` |
| P02 | E-BCC-2 | No se puede ubicar un Crucero horizontal fuera del tablero | `ubicacion.feature` |
| P03 | E-BCC-3 | No se puede ubicar un Crucero horizontal sobre una celda ocupada | `ubicacion.feature` |
| P04 | E-BCC-1 | No se puede ubicar un barco para un jugador ajeno | `ubicacion.feature` |
| P05 | E-BCC-4 | Un Crucero vertical se puede ubicar en celdas libres | `ubicacion.feature` |
| P06 | E-BCC-0 | Un Crucero horizontal se puede ubicar en celdas libres | `ubicacion.feature` |
| P07 | E-BCC-6 | Un Capital horizontal se puede ubicar en celdas libres | `ubicacion.feature` |
| P08 | E-BCC-7 | No se puede ubicar un barco después del primer disparo | `ubicacion.feature` |

---

## Resumen

- **PWC**: aplicado al disparo válido (Modelo B). Los 10 pares quedan cubiertos
  por S01, S02, S03, S07, S08, S10–S16 y P09.
- **BCC**: aplicado a la ubicación de barcos (Modelo E). Los 8 requisitos quedan
  cubiertos por P02–P08 y M01.
- Ambos particionados quedan implementados como tests BDD ejecutables y sin
  requisitos pendientes.
