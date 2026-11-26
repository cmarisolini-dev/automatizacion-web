package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import org.example.Pages.CartPage;
import org.example.Utils.WebWait;
import org.openqa.selenium.*;
import java.util.*;

public final class CartProducts {
    private CartProducts() {}
    public record Snapshot(Map<String,Integer> products, int total) {}
    private static Snapshot read(WebDriver driver) {
        Map<String,Integer> products = new LinkedHashMap<>();
        for (WebElement row : driver.findElements(CartPage.ROWS_BY)) {
            List<WebElement> cells = row.findElements(CartPage.CELLS_BY);
            if (cells.size() < 4) return null;
            String name = cells.get(1).getText().trim();
            String rawPrice = cells.get(2).getText().trim();
            if (name.isEmpty() || !rawPrice.matches("[0-9]+")) return null;
            if (products.containsKey(name)) {
                // Representar cada fila repetida para que la comparacion exacta la rechace.
                String duplicate = name + " [duplicado]";
                while (products.containsKey(duplicate)) duplicate += " [duplicado]";
                products.put(duplicate, Integer.parseInt(rawPrice));
            } else products.put(name, Integer.parseInt(rawPrice));
        }
        String raw = driver.findElement(CartPage.TOTAL_BY).getText().trim();
        if (!raw.isEmpty() && !raw.matches("[0-9]+")) return null;
        return new Snapshot(products, raw.isEmpty() ? 0 : Integer.parseInt(raw));
    }
    public static Question<Snapshot> matching(Map<String,Integer> expected) {
        int total = expected.values().stream().mapToInt(Integer::intValue).sum();
        Snapshot wanted = new Snapshot(expected,total);
        return actor -> {
            java.util.concurrent.atomic.AtomicReference<Snapshot> last = new java.util.concurrent.atomic.AtomicReference<>();
            try {
                return WebWait.until(actor, driver -> {
                    Snapshot actual = read(driver);
                    if (actual != null) last.set(actual);
                    return wanted.equals(actual) ? actual : null;
                });
            } catch (TimeoutException ex) {
                // Si hay una lectura completa, devolverla para que Hamcrest muestre la diferencia real.
                if (last.get() != null) return last.get();
                throw new AssertionError("Carrito sin lectura completa. Esperado: " + wanted, ex);
            }
        };
    }

}
