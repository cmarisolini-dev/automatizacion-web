package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import org.example.Pages.ProductPage;
import org.example.Utils.WebWait;

public final class ProductDetails {
    private ProductDetails() {}
    public static Question<String> name() { return actor -> WebWait.text(actor, ProductPage.NAME_BY); }
    public static Question<Integer> price() { return actor -> Integer.parseInt(WebWait.text(actor, ProductPage.PRICE_BY).replaceAll("[^0-9]", "")); }
    public static Question<String> description() { return actor -> WebWait.text(actor, ProductPage.DESCRIPTION_BY); }
    public static Question<Boolean> image() { return actor -> { WebWait.visible(actor, ProductPage.IMAGE_BY); return true; }; }

}
