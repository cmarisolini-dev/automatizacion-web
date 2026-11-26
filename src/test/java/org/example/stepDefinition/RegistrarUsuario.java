package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class RegistrarUsuario {
@And("selecciona el boton de registro")
public void open() { theActorInTheSpotlight().attemptsTo(net.serenitybdd.screenplay.actions.Click.on(org.example.Pages.RegisterPage.OPEN)); }
@And("ingresa un nombre de usuario {string} y contrasenia {string}")
public void fill(String username, String password) {
    Actor actor = theActorInTheSpotlight();
    WebWait.visible(actor, org.example.Pages.RegisterPage.USER_BY);
    actor.attemptsTo(net.serenitybdd.screenplay.actions.Enter.theValue(TestData.uniqueUser(username)).into(org.example.Pages.RegisterPage.USER),
        net.serenitybdd.screenplay.actions.Enter.theValue(password).into(org.example.Pages.RegisterPage.PASSWORD));
}
@When("selecciona el boton registrar")
public void register() { WebWait.clickAndRememberAlert(theActorInTheSpotlight(), org.example.Pages.RegisterPage.SUBMIT_BY); }
@Then("se realiza el registro de manera exitosa")
public void success() { theActorInTheSpotlight().should(seeThat("Registro", ResponseCode.alertMessage(), equalTo("Sign up successful."))); }

}
