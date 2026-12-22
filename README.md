# Batalla Naval

Proyecto de entrega para la materia **Ingeniería de Software**. Implementación en Java de distintas versiones del juego Batalla Naval, con arquitectura MVC, patrones de diseño, tests de aceptación (BDD con Cucumber) y medición de cobertura con JaCoCo.

## Datos del proyecto

| Dato | Valor |
| --- | --- |
| Lenguaje | Java 21 |
| Build / tareas | Gradle 8.14 (wrapper incluido) |
| Tests unitarios | JUnit 5 |
| Tests de aceptación | Cucumber (Gherkin en español) |
| Cobertura | JaCoCo (mínimo 80% de líneas y ramas) |
| Diagramas | PlantUML |
| Interacción | Consola |

### Versiones jugables

El menú permite elegir entre cuatro versiones:

1. **Versión 1** – flota clásica; gana quien hunde toda la flota.
2. **Versión 2** – hundir el capital.
3. **Versión 3** – flota o capital (alternativa).
4. **Versión 4** – hundir un tipo de barco elegido por el jugador (submarino, crucero o capital).

La selección de versión y de los barcos/criterios se resuelve con **Abstract Factory** y **Factory Method**.

## Requisitos

- JDK 21 instalado (`java -version`).
- No hace falta instalar Gradle: se usa el wrapper `./gradlew`.

## Cómo ejecutar el juego

```bash
./gradlew run
```

Se abre el menú en consola para elegir la versión, ubicar la flota y jugar por turnos. Al terminar una partida se puede jugar otra vez.

## Cómo testear

Ejecutar toda la suite (tests unitarios + escenarios Cucumber):

```bash
./gradlew test
```

El reporte HTML queda en `build/reports/tests/test/index.html`.

Ver la cobertura (el reporte se genera automáticamente después de `test`):

```bash
./gradlew jacocoTestReport
```

Reporte de cobertura en `build/reports/jacoco/test/html/index.html`.

Verificar el umbral de cobertura (falla si baja del 80%):

```bash
./gradlew jacocoTestCoverageVerification
```

Los escenarios de aceptación están en `src/test/resources/features/`:

- `juego.feature` – reglas de disparo y condiciones de victoria.
- `particion-disparo-pwc.feature` – partición PWC de disparos válidos.
- `particion-ubicacion-bcc.feature` – partición BCC de ubicación de barcos.
- `versiones.feature` – flotas y versiones disponibles.
- `mvc.feature` – interacción entre controlador, modelo y vista.
- `consola.feature` – interacción por consola.
- `sesion.feature` – flujo de sesión/revancha.

## Cómo generar el UML

```bash
./gradlew generateUml
```

Genera el diagrama desde `etapas/uml-batalla-naval-v3.puml` y lo exporta como PNG en `etapas/uml-batalla-naval-v3.png`.

## Estructura del proyecto

```
src/main/java/batallanaval/
  App.java          Punto de entrada (menú y ciclo de partidas)
  model/            Tablero, barcos, jugador, flota, posición, reglas del juego
  rules/            Criterios de terminación (Strategy)
  factory/          Factories de barcos, criterios y versiones (Abstract Factory)
  controller/       GameController (MVC)
  view/             Vista de consola y menú
src/test/java/      Tests unitarios y runners de Cucumber
src/test/resources/features/   Escenarios BDD (Gherkin)
docs/               Enunciado
etapas/             Diagramas UML
```

