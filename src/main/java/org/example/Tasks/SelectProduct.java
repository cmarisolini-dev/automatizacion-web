package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.*;
import org.example.Utils.WebWait;

public final class SelectProduct {
    private SelectProduct() {}
    public static Performable named(String name) {
        return Task.where("{0} abre el detalle de " + name, actor -> {
            WebWait.click(actor, CatalogPage.productBy(name));
            WebWait.textIs(actor, ProductPage.NAME_BY, name);
            WebWait.visible(actor, ProductPage.ADD_BY);
        });
    }

}
