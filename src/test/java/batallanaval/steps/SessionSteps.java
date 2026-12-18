package batallanaval.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import batallanaval.controller.GameController;
import batallanaval.view.FakeGameView;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

public class SessionSteps {

    private FakeGameView view;
    private GameController controller;

    @Dado("una sesión con elección de versión {int} y sin revancha")
    public void aSessionWithVersionAndNoReplay(int version) {
        view = new FakeGameView();
        view.enqueueVersionChoice(version);
        view.enqueueReplayChoice(false);
        controller = new GameController(view);
    }

    @Dado("una sesión con elecciones de versión {int} y {int} y sin revancha")
    public void aSessionWithInvalidThenValidVersion(int first, int second) {
        view = new FakeGameView();
        view.enqueueVersionChoice(first);
        view.enqueueVersionChoice(second);
        view.enqueueReplayChoice(false);
        controller = new GameController(view);
    }

    @Cuando("se ejecuta la sesión")
    public void theSessionRuns() {
        controller.runSession();
    }

    @Entonces("la vista mostró las versiones")
    public void viewShowedVersions() {
        assertTrue(view.lastVersions().size() > 0);
        assertTrue(view.events().contains("versions"));
    }

    @Entonces("la vista pidió la elección de versión")
    public void viewAskedForVersion() {
        assertTrue(view.events().contains("readVersion"));
    }

    @Entonces("la vista pidió la revancha")
    public void viewAskedForReplay() {
        assertTrue(view.events().contains("readReplay"));
    }

    @Entonces("la vista mostró un error")
    public void viewShowedError() {
        assertTrue(view.events().contains("error"));
    }

    @Entonces("la vista pidió la elección de versión {int} veces")
    public void viewAskedForVersionNTimes(int times) {
        assertEquals(times, view.events().stream().filter("readVersion"::equals).count());
    }
}
