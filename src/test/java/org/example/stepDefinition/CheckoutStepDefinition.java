package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class CheckoutStepDefinition {
@When("completa la compra con nombre {string} y tarjeta ficticia {string}")
public void purchase(String name, String card) {
    theActorInTheSpotlight().attemptsTo(PlaceOrder.with(name,card,false));
}
@When("intenta comprar con nombre {string} y tarjeta ficticia {string}")
public void rejected(String name, String card) {
    theActorInTheSpotlight().attemptsTo(PlaceOrder.with(name,card,true));
}
@Then("la confirmacion de compra muestra a {string} y el importe {int}")
public void confirmation(String name,int amount) {
    Actor actor = theActorInTheSpotlight();
    actor.should(seeThat("Confirmacion", PurchaseConfirmation.title(), equalTo("Thank you for your purchase!")),
        seeThat("Nombre de comprador", PurchaseConfirmation.details(), containsString("Name: " + name)),
        seeThat("Importe de compra", PurchaseConfirmation.details(), containsString("Amount: " + amount + " USD")),
        seeThat("Identificador de compra", PurchaseConfirmation.details(), containsString("Id:")));
}
@Then("el formulario de compra sigue abierto")
public void formOpen() { theActorInTheSpotlight().should(seeThat("Formulario visible", PurchaseConfirmation.formOpen(), equalTo(true))); }

}
