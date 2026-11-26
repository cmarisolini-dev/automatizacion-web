package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Utils.WebWait;
import org.example.Pages.CartPage;

public final class RemoveProduct {
    private RemoveProduct() {}
    public static Performable named(String name) {
        return Task.where("{0} elimina " + name + " del carrito", actor -> WebWait.click(actor, CartPage.deleteBy(name)));
    }

}
