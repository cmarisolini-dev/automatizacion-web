package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import org.example.Pages.CatalogPage;
import org.example.Utils.WebWait;
import java.util.*;
import org.openqa.selenium.WebElement;

public final class CatalogProducts {
    private CatalogProducts() {}
    public static Question<Set<String>> matching(Set<String> expected) {
        return actor -> WebWait.until(actor, driver -> {
            Set<String> actual = new LinkedHashSet<>();
            for (WebElement e : driver.findElements(CatalogPage.PRODUCTS_BY)) if (e.isDisplayed()) actual.add(e.getText().trim());
            return actual.equals(expected) ? actual : null;
        });
    }

}
