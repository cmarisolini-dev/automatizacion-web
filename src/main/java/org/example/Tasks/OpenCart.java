package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.CartPage;
import org.example.Utils.WebWait;

public final class OpenCart {
    private OpenCart() {}
    public static Performable now() {
        return Task.where("{0} abre el carrito", actor -> {
            WebWait.click(actor, CartPage.OPEN_BY);
            WebWait.visible(actor, CartPage.ORDER_BY);
        });
    }

}
