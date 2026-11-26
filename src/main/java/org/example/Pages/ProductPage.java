package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class ProductPage {
    private ProductPage() {}
    public static final By NAME_BY = By.cssSelector("#tbodyid h2.name");
    public static final Target NAME = Target.the("ProductPage: NAME").located(NAME_BY);
    public static final By PRICE_BY = By.cssSelector("#tbodyid h3.price-container");
    public static final Target PRICE = Target.the("ProductPage: PRICE").located(PRICE_BY);
    public static final By DESCRIPTION_BY = By.cssSelector("#more-information p");
    public static final Target DESCRIPTION = Target.the("ProductPage: DESCRIPTION").located(DESCRIPTION_BY);
    public static final By IMAGE_BY = By.cssSelector("#imgp img");
    public static final Target IMAGE = Target.the("ProductPage: IMAGE").located(IMAGE_BY);
    public static final By ADD_BY = By.linkText("Add to cart");
    public static final Target ADD = Target.the("ProductPage: ADD").located(ADD_BY);

}
