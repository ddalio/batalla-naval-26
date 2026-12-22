# Ejercicio 3: particionado del espacio de entradas

Este documento cubre el ejercicio 3 del enunciado con dos particionados que se
implementan como tests BDD:

- **Funcionalidad Disparos**: disparo válido, cubierto con **PWC** en
  `src/test/resources/features/particion-disparo-pwc.feature`.
- **Funcionalidad Ubicación de Barcos**: ubicación de barcos, cubierto con **BCC**
  en `src/test/resources/features/particion-ubicacion-bcc.feature`.

Los requisitos irrealizables se describen por separado al final.

## Convenciones

- **Existente**: el requisito está cubierto por un escenario BDD del proyecto.
- Los escenarios de partición están separados en archivos dedicados para
  facilitar la explicación del ejercicio.
- Sxx: escenario general de `src/test/resources/features/juego.feature`.
- DP-PWC-x: escenario de partición de disparos en `particion-disparo-pwc.feature`.
- UB-BCC-x: escenario de partición de ubicación en `particion-ubicacion-bcc.feature`.
- Los tags de requisitos PWC se nombran con el par de bloques (`B-PWC-Xb1-Yb2`).
- Los tags de requisitos BCC se nombran con el bloque cambiado respecto de la base (`E-BCC-E1b2`), y la base con todos sus bloques (`E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1`).
- M01: escenario de integración MVC en `mvc.feature`.

Inventario de tests BDD relevantes:

| ID | Archivo | Escenario / ejemplo |
| --- | --- | --- |
| S01 | juego.feature | Gana hundiendo el último barco enemigo |
| S02 | juego.feature | Un impacto que no termina el juego da turno extra |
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
| DP-PWC-1 | particion-disparo-pwc.feature | Agua pasa el turno y el juego continúa |
| DP-PWC-2 | particion-disparo-pwc.feature | Impacto que no hunde conserva el turno y el juego continúa |
| DP-PWC-3 | particion-disparo-pwc.feature | Hundido que no termina conserva el turno y el juego continúa |
| DP-PWC-4 | particion-disparo-pwc.feature | Hundido que termina la partida da la victoria al tirador |
| UB-BCC-0 | particion-ubicacion-bcc.feature | Base - Crucero horizontal en celdas libres antes del primer disparo |
| UB-BCC-1 | particion-ubicacion-bcc.feature | Jugador que no participa no puede ubicar barcos |
| UB-BCC-2 | particion-ubicacion-bcc.feature | No se puede ubicar un Crucero horizontal fuera del tablero |
| UB-BCC-3 | particion-ubicacion-bcc.feature | No se puede ubicar un Crucero horizontal sobre una celda ocupada |
| UB-BCC-4 | particion-ubicacion-bcc.feature | Un Crucero vertical se puede ubicar en celdas libres |
| UB-BCC-5 | particion-ubicacion-bcc.feature | Un Barco horizontal se puede ubicar en celdas libres |
| UB-BCC-6 | particion-ubicacion-bcc.feature | Un Capital horizontal se puede ubicar en celdas libres |
| UB-BCC-7 | particion-ubicacion-bcc.feature | No se puede ubicar un barco después del primer disparo |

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

| Requisito | Par cubierto | Par en bloques | Test BDD | Estado |
| --- | --- | --- | --- | --- |
| B-PWC-Xb1-Yb2 | (agua, oponente) | (Xb1, Yb2) | DP-PWC-1 | Existente |
| B-PWC-Xb2-Yb1 | (impacto, mismo) | (Xb2, Yb1) | DP-PWC-2 | Existente |
| B-PWC-Xb3-Yb1 | (hundido, mismo) | (Xb3, Yb1) | DP-PWC-3 | Existente |
| B-PWC-Xb1-Zb1 | (agua, continúa) | (Xb1, Zb1) | DP-PWC-1 | Existente |
| B-PWC-Xb2-Zb1 | (impacto, continúa) | (Xb2, Zb1) | DP-PWC-2 | Existente |
| B-PWC-Xb3-Zb1 | (hundido, continúa) | (Xb3, Zb1) | DP-PWC-3 | Existente |
| B-PWC-Xb3-Zb2 | (hundido, termina) | (Xb3, Zb2) | DP-PWC-4 | Existente |
| B-PWC-Yb2-Zb1 | (oponente, continúa) | (Yb2, Zb1) | DP-PWC-1 | Existente |
| B-PWC-Yb1-Zb1 | (mismo, continúa) | (Yb1, Zb1) | DP-PWC-2, DP-PWC-3 | Existente |
| B-PWC-Yb1-Zb2 | (mismo, termina) | (Yb1, Zb2) | DP-PWC-4 | Existente |

Los 4 escenarios agrupados cubren los 10 pares PWC sin duplicar casos. Otros
escenarios generales de `juego.feature` también ejercitan estas combinaciones
(por ejemplo S01, S02, S07, S10-S16), pero la cobertura de partición se explica
con los escenarios `DP-PWC-*`.

Conclusión: **PWC queda cubierto al 100%** por los tests de partición.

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
| E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1 | ninguno (base, Crucero horizontal) | ubicación válida | UB-BCC-0 | Existente |
| E-BCC-E1b2 | jugador ajeno | `IllegalArgumentException` | UB-BCC-1 | Existente |
| E-BCC-E2b2 | fuera del tablero | `InvalidPlacementException` | UB-BCC-2 | Existente |
| E-BCC-E3b2 | celdas ocupadas | `InvalidPlacementException` | UB-BCC-3 | Existente |
| E-BCC-E4b2 | orientación vertical (Crucero vertical) | ubicación válida de largo 3 | UB-BCC-4 | Existente |
| E-BCC-E5b2 | tipo Barco (horizontal) | ubicación válida de largo 1 | UB-BCC-5 | Existente |
| E-BCC-E5b3 | tipo Capital (horizontal) | ubicación válida de largo 5 | UB-BCC-6 | Existente |
| E-BCC-E6b2 | después del primer disparo | `IllegalStateException` | UB-BCC-7 | Existente |

Los escenarios `UB-BCC-*` quedan separados en un feature dedicado y cada uno
comenta el caso base o el bloque que cambia. Los escenarios S08, S09 y S11
también ejercitan orientación/largo al construir el tablero con `BoardParser`,
pero los requisitos BCC de `Game.placeShip` quedan cubiertos por UB-BCC-0..7.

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
| DP-PWC-1 | B-PWC-Xb1-Yb2, B-PWC-Xb1-Zb1, B-PWC-Yb2-Zb1 | Agua pasa el turno y el juego continúa | `particion-disparo-pwc.feature` |
| DP-PWC-2 | B-PWC-Xb2-Yb1, B-PWC-Xb2-Zb1, B-PWC-Yb1-Zb1 | Impacto que no hunde conserva el turno y el juego continúa | `particion-disparo-pwc.feature` |
| DP-PWC-3 | B-PWC-Xb3-Yb1, B-PWC-Xb3-Zb1, B-PWC-Yb1-Zb1 | Hundido que no termina conserva el turno y el juego continúa | `particion-disparo-pwc.feature` |
| DP-PWC-4 | B-PWC-Xb3-Zb2, B-PWC-Yb1-Zb2 | Hundido que termina la partida da la victoria al tirador | `particion-disparo-pwc.feature` |
| UB-BCC-0 | E-BCC-E1b1-E2b1-E3b1-E4b1-E5b1-E6b1 | Base - Crucero horizontal en celdas libres antes del primer disparo | `particion-ubicacion-bcc.feature` |
| UB-BCC-1 | E-BCC-E1b2 | Jugador que no participa no puede ubicar barcos | `particion-ubicacion-bcc.feature` |
| UB-BCC-2 | E-BCC-E2b2 | No se puede ubicar un Crucero horizontal fuera del tablero | `particion-ubicacion-bcc.feature` |
| UB-BCC-3 | E-BCC-E3b2 | No se puede ubicar un Crucero horizontal sobre una celda ocupada | `particion-ubicacion-bcc.feature` |
| UB-BCC-4 | E-BCC-E4b2 | Un Crucero vertical se puede ubicar en celdas libres | `particion-ubicacion-bcc.feature` |
| UB-BCC-5 | E-BCC-E5b2 | Un Barco horizontal se puede ubicar en celdas libres | `particion-ubicacion-bcc.feature` |
| UB-BCC-6 | E-BCC-E5b3 | Un Capital horizontal se puede ubicar en celdas libres | `particion-ubicacion-bcc.feature` |
| UB-BCC-7 | E-BCC-E6b2 | No se puede ubicar un barco después del primer disparo | `particion-ubicacion-bcc.feature` |

---

## Resumen

- **PWC**: aplicado al disparo válido (Modelo B). Los 10 pares quedan cubiertos
  por 4 escenarios agrupados en `particion-disparo-pwc.feature` (DP-PWC-1..4).
- **BCC**: aplicado a la ubicación de barcos (Modelo E). Los 8 requisitos quedan
  cubiertos por 8 escenarios en `particion-ubicacion-bcc.feature` (UB-BCC-0..7).
- Los escenarios de partición quedaron separados de los escenarios generales para
  facilitar la explicación al profesor, y usan comentarios Gherkin para indicar
  bloques y requisitos cubiertos.
