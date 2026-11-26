package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CartPage {
    private CartPage() {}
    public static final By OPEN_BY = By.id("cartur");
    public static final Target OPEN = Target.the("CartPage: OPEN").located(OPEN_BY);
    public static final By ROWS_BY = By.cssSelector("#tbodyid tr");
    public static final Target ROWS = Target.the("CartPage: ROWS").located(ROWS_BY);
    public static final By TOTAL_BY = By.id("totalp");
    public static final Target TOTAL = Target.the("CartPage: TOTAL").located(TOTAL_BY);
    public static final By ORDER_BY = By.xpath("//button[normalize-space()='Place Order']");
    public static final Target ORDER = Target.the("CartPage: ORDER").located(ORDER_BY);
    public static final By CELLS_BY = By.tagName("td");
    public static By deleteBy(String product) {
        return By.xpath("//tbody[@id='tbodyid']/tr[td[2][normalize-space()='" + product + "']]//a[normalize-space()='Delete']");
    }
    public static Target delete(String product) {
        return Target.the("Eliminar " + product).located(deleteBy(product));
    }

}
