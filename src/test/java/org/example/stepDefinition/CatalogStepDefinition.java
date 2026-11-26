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

public class CatalogStepDefinition {
@When("selecciona la categoria {string}")
public void category(String name) { theActorInTheSpotlight().attemptsTo(SelectCategory.named(name)); }
@Then("el catalogo muestra exclusivamente {string}")
public void products(String names) {
    Set<String> expected = new LinkedHashSet<>(Arrays.asList(names.split(";")));
    theActorInTheSpotlight().should(seeThat("Productos de categoria", CatalogProducts.matching(expected), equalTo(expected)));
}

}
