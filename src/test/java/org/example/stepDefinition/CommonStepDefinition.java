package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class CommonStepDefinition {
@Given("el {actor} esta en la pagina de inicio")
public void home(Actor actor) {
    actor.attemptsTo(StartGuestSession.now());
}
@Then("se muestra la alerta {string}")
public void alert(String expected) {
    // Demoblaze puede omitir el punto final en mensajes de alerta; no se admiten otros textos.
    Actor actor = theActorInTheSpotlight();
    actor.should(seeThat("Texto de alerta", ResponseCode.alertMessage(), anyOf(equalTo(expected), equalTo(expected + "."))));
}

}
