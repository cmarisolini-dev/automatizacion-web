package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CheckoutPage {
    private CheckoutPage() {}
    public static final By MODAL_BY = By.id("orderModal");
    public static final Target MODAL = Target.the("CheckoutPage: MODAL").located(MODAL_BY);
    public static final By NAME_BY = By.id("name");
    public static final Target NAME = Target.the("CheckoutPage: NAME").located(NAME_BY);
    public static final By COUNTRY_BY = By.id("country");
    public static final Target COUNTRY = Target.the("CheckoutPage: COUNTRY").located(COUNTRY_BY);
    public static final By CITY_BY = By.id("city");
    public static final Target CITY = Target.the("CheckoutPage: CITY").located(CITY_BY);
    public static final By CARD_BY = By.id("card");
    public static final Target CARD = Target.the("CheckoutPage: CARD").located(CARD_BY);
    public static final By MONTH_BY = By.id("month");
    public static final Target MONTH = Target.the("CheckoutPage: MONTH").located(MONTH_BY);
    public static final By YEAR_BY = By.id("year");
    public static final Target YEAR = Target.the("CheckoutPage: YEAR").located(YEAR_BY);
    public static final By PURCHASE_BY = By.xpath("//button[normalize-space()='Purchase']");
    public static final Target PURCHASE = Target.the("CheckoutPage: PURCHASE").located(PURCHASE_BY);
    public static final By CONFIRMATION_BY = By.cssSelector(".sweet-alert.showSweetAlert h2");
    public static final Target CONFIRMATION = Target.the("CheckoutPage: CONFIRMATION").located(CONFIRMATION_BY);
    public static final By DETAILS_BY = By.cssSelector(".sweet-alert.showSweetAlert p.lead");
    public static final Target DETAILS = Target.the("CheckoutPage: DETAILS").located(DETAILS_BY);
    public static final By OK_BY = By.cssSelector(".sweet-alert.showSweetAlert button.confirm");
    public static final Target OK = Target.the("CheckoutPage: OK").located(OK_BY);

}
