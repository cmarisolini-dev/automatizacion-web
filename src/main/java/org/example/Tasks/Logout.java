package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.LoginPage;
import org.example.Utils.WebWait;

public final class Logout {
    private Logout() {}
    public static Performable now() {
        return Task.where("{0} cierra la sesion", actor -> {
            WebWait.click(actor, LoginPage.LOGOUT_BY);
            WebWait.visible(actor, LoginPage.OPEN_BY);
            WebWait.hidden(actor, LoginPage.WELCOME_BY);
            WebWait.hidden(actor, LoginPage.LOGOUT_BY);
        });
    }

}
