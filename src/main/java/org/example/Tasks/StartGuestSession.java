package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.LoginPage;
import org.example.Utils.WebWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public final class StartGuestSession {
    private StartGuestSession() {}
    public static Performable now() {
        return Task.where("{0} inicia una sesion aislada de invitado", actor -> {
            actor.attemptsTo(NagivateHome.theHomePage());
            WebDriver driver = WebWait.driver(actor);
            // Solo limpia el perfil de prueba automatizado, nunca datos del servidor.
            driver.manage().deleteAllCookies();
            ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
            driver.navigate().refresh();
            WebWait.visible(actor, LoginPage.OPEN_BY);
            WebWait.hidden(actor, LoginPage.WELCOME_BY);
            WebWait.hidden(actor, LoginPage.LOGOUT_BY);
        });
    }
}
