package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class LoginStepDefinition {
@Given("dispone de una cuenta propia de tipo {string}")
public void account(String prefix) {
    Actor actor = theActorInTheSpotlight();
    String username = TestData.uniqueUser(prefix);
    actor.remember("username", username);
    actor.attemptsTo(RegisterAccount.with(username, TestData.PASSWORD));
}
@When("inicia sesion con su cuenta")
public void validLogin() {
    Actor actor = theActorInTheSpotlight();
    actor.attemptsTo(Login.with(actor.recall("username"), TestData.PASSWORD, false));
}
@Given("comprueba que su cuenta permite iniciar sesion")
public void verifyExistingAccount() {
    Actor actor = theActorInTheSpotlight();
    actor.attemptsTo(Login.with(actor.recall("username"), TestData.PASSWORD, false));
    welcome();
    actor.attemptsTo(Logout.now());
    guest();
}
@When("intenta iniciar sesion con contrasena incorrecta")
public void wrongPassword() {
    Actor actor = theActorInTheSpotlight();
    actor.attemptsTo(Login.with(actor.recall("username"), "WrongQaPassword!", true));
}
@When("intenta iniciar sesion con un usuario inexistente")
public void missingUser() {
    theActorInTheSpotlight().attemptsTo(Login.with(TestData.uniqueUser("inexistente"), TestData.PASSWORD, true));
}
@When("intenta iniciar sesion sin nombre de usuario")
public void blankUser() {
    theActorInTheSpotlight().attemptsTo(Login.with("", TestData.PASSWORD, true));
}
@Then("se muestra el saludo de su cuenta")
public void welcome() {
    Actor actor = theActorInTheSpotlight();
    actor.should(seeThat("Saludo de usuario", LoginStatus.welcome(), equalTo("Welcome " + actor.<String>recall("username"))));
}
@Then("el usuario permanece sin sesion iniciada")
public void guest() { theActorInTheSpotlight().should(seeThat("Sesion no iniciada", LoginStatus.guest(), equalTo(true))); }

}
