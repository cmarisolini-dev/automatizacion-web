package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import org.example.Pages.CheckoutPage;
import org.example.Utils.WebWait;

public final class PurchaseConfirmation {
    private PurchaseConfirmation() {}
    public static Question<String> title() { return actor -> WebWait.text(actor, CheckoutPage.CONFIRMATION_BY); }
    public static Question<String> details() { return actor -> WebWait.text(actor, CheckoutPage.DETAILS_BY); }
    public static Question<Boolean> formOpen() { return actor -> WebWait.driver(actor).findElement(CheckoutPage.MODAL_BY).isDisplayed(); }

}
