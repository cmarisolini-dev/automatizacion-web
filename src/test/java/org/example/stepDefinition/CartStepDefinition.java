package org.example.stepDefinition;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.*;
import org.example.Questions.*;
import org.example.Utils.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.*;
import java.util.*;

public class CartStepDefinition {
@When("agrega el producto al carrito")
public void add() { theActorInTheSpotlight().attemptsTo(AddProductToCart.now()); }
@Given("agrega desde el catalogo {string} de la categoria {string}")
public void addFromCatalog(String name, String category) {
    Actor actor = theActorInTheSpotlight();
    actor.attemptsTo(NagivateHome.theHomePage(), SelectCategory.named(category), SelectProduct.named(name), AddProductToCart.now());
    actor.should(seeThat("Producto agregado", ResponseCode.alertMessage(), anyOf(equalTo("Product added"),equalTo("Product added."))));
}
@When("abre el carrito")
public void cart() { theActorInTheSpotlight().attemptsTo(OpenCart.now()); }
@When("elimina del carrito el producto {string}")
public void remove(String name) { theActorInTheSpotlight().attemptsTo(RemoveProduct.named(name)); }
@Then("el carrito contiene exactamente {string} y el total es {int}")
public void contents(String entries, int total) {
    Map<String,Integer> expected = new LinkedHashMap<>();
    if (!entries.isEmpty()) for (String entry : entries.split(";")) {
        String[] pair = entry.split("=",2); expected.put(pair[0], Integer.parseInt(pair[1]));
    }
    Actor actor = theActorInTheSpotlight();
    actor.should(seeThat("Productos, precios y total del carrito", CartProducts.matching(expected), equalTo(new CartProducts.Snapshot(expected,total))));
}

}
