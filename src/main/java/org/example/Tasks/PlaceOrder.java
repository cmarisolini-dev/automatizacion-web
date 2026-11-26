package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import org.example.Pages.CheckoutPage;
import org.example.Pages.CartPage;
import org.example.Utils.WebWait;

public final class PlaceOrder {
    private PlaceOrder() {}
    public static Performable with(String name, String card, boolean expectsAlert) {
        return Task.where("{0} completa una compra simulada", actor -> {
            actor.attemptsTo(Click.on(CartPage.ORDER));
            WebWait.visible(actor, CheckoutPage.NAME_BY);
            actor.attemptsTo(Enter.theValue(name).into(CheckoutPage.NAME),
                Enter.theValue("Peru").into(CheckoutPage.COUNTRY),
                Enter.theValue("Trujillo").into(CheckoutPage.CITY),
                Enter.theValue(card).into(CheckoutPage.CARD),
                Enter.theValue("12").into(CheckoutPage.MONTH),
                Enter.theValue("2030").into(CheckoutPage.YEAR));
            if (expectsAlert) WebWait.clickAndRememberAlert(actor, CheckoutPage.PURCHASE_BY);
            else actor.attemptsTo(Click.on(CheckoutPage.PURCHASE));
        });
    }

}
