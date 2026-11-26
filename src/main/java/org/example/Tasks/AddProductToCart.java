package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.ProductPage;
import org.example.Utils.WebWait;

public final class AddProductToCart {
    private AddProductToCart() {}
    public static Performable now() {
        return Task.where("{0} agrega el producto al carrito y lee la alerta", actor ->
            WebWait.clickAndRememberAlert(actor, ProductPage.ADD_BY));
    }

}
