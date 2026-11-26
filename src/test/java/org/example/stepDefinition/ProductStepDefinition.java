package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;

public class ProductStepDefinition {
@When("abre el producto {string}")
public void product(String name) { theActorInTheSpotlight().attemptsTo(SelectProduct.named(name)); }
@Then("el detalle muestra {string} con precio {int} descripcion e imagen")
public void detail(String name, int price) {
    theActorInTheSpotlight().should(seeThat("Nombre", ProductDetails.name(), equalTo(name)),
        seeThat("Precio USD", ProductDetails.price(), equalTo(price)),
        seeThat("Descripcion", ProductDetails.description(), not(equalTo(""))),
        seeThat("Imagen visible", ProductDetails.image(), equalTo(true)));
}

}
