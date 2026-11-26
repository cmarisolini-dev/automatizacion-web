package org.example.Utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.function.Function;

public final class WebWait {
    private WebWait() {}
    public static WebDriver driver(Actor actor) { return BrowseTheWeb.as(actor).getDriver(); }
    public static <T> T until(Actor actor, Function<WebDriver,T> condition) {
        return new WebDriverWait(driver(actor), Duration.ofSeconds(20))
            .ignoring(StaleElementReferenceException.class).until(condition);
    }
    public static void click(Actor actor, By selector) {
        until(actor, d -> {
            try {
                WebElement element = d.findElement(selector);
                if (!element.isDisplayed() || !element.isEnabled()) return false;
                element.click();
                return true;
            } catch (StaleElementReferenceException | ElementNotInteractableException ex) {
                // El DOM puede cambiar entre localizar y pulsar. Se vuelve a localizar.
                return false;
            }
        });
    }
    public static void fill(Actor actor, By selector, String value) {
        until(actor, d -> {
            WebElement element = d.findElement(selector);
            if (!element.isDisplayed() || !element.isEnabled()) return false;
            element.clear();
            if (!value.isEmpty()) element.sendKeys(value);
            return value.equals(element.getAttribute("value"));
        });
    }
    public static String text(Actor actor, By selector) {
        return until(actor, d -> {
            WebElement e = d.findElement(selector);
            String text = e.getText().trim();
            return e.isDisplayed() && !text.isEmpty() ? text : null;
        });
    }
    public static void hidden(Actor actor, By selector) {
        until(actor, ExpectedConditions.invisibilityOfElementLocated(selector));
    }
    public static void visible(Actor actor, By selector) {
        until(actor, ExpectedConditions.visibilityOfElementLocated(selector));
    }
    public static void textIs(Actor actor, By selector, String expected) {
        until(actor, d -> { WebElement e = d.findElement(selector); return e.isDisplayed() && expected.equals(e.getText().trim()); });
    }
    public static String alert(Actor actor) {
        Alert alert = until(actor, ExpectedConditions.alertIsPresent());
        String message = alert.getText();
        alert.accept();
        return message;
    }
    public static void clickAndRememberAlert(Actor actor, By selector) {
        // Capturar la alerta antes de que Serenity tome la siguiente captura.
        click(actor, selector);
        actor.remember("lastAlert", alert(actor));
    }

}
