package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CatalogPage {
    private CatalogPage() {}
    public static final By PRODUCTS_BY = By.cssSelector("#tbodyid .card-title a");
    public static final Target PRODUCTS = Target.the("CatalogPage: PRODUCTS").located(PRODUCTS_BY);
    public static final By CATEGORIES_BY = By.id("cat");
    public static final Target CATEGORIES = Target.the("CatalogPage: CATEGORIES").located(CATEGORIES_BY);
    public static By categoryBy(String name) { return By.linkText(name); }
    public static By productBy(String name) { return By.xpath("//*[@id='tbodyid']//a[normalize-space()='" + name + "']"); }
    public static Target category(String name) {
        return Target.the("Categoria " + name).located(categoryBy(name));
    }
    public static Target product(String name) {
        return Target.the("Producto " + name).located(productBy(name));
    }

}
