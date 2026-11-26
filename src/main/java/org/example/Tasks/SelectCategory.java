package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.CatalogPage;
import org.example.Utils.WebWait;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.*;

public final class SelectCategory {
    private SelectCategory() {}
    public static Performable named(String name) {
        return Task.where("{0} selecciona la categoria " + name, actor -> {
            // Cada flujo llega desde la portada: esperar la carga inicial antes de filtrar.
            WebElement previous = WebWait.until(actor, driver -> {
                List<WebElement> links = driver.findElements(CatalogPage.PRODUCTS_BY);
                return links.size() == 9 ? links.get(0) : null;
            });
            WebWait.click(actor, CatalogPage.categoryBy(name));
            WebWait.until(actor, ExpectedConditions.stalenessOf(previous));
            int count = switch (name) {
                case "Phones" -> 7;
                case "Laptops" -> 6;
                case "Monitors" -> 2;
                default -> throw new IllegalArgumentException("Categoria desconocida: " + name);
            };
            WebWait.until(actor, driver -> {
                List<WebElement> links = driver.findElements(CatalogPage.PRODUCTS_BY);
                return links.size() == count && links.stream().allMatch(e -> e.isDisplayed() && !e.getText().isBlank());
            });
        });
    }
}
