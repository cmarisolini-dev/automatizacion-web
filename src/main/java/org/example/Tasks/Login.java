package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.LoginPage;
import org.example.Utils.WebWait;

public final class Login {
    private Login() {}
    public static Performable with(String username, String password, boolean expectsAlert) {
        return Task.where("{0} envia el formulario de inicio de sesion", actor -> {
            WebWait.click(actor, LoginPage.OPEN_BY);
            WebWait.visible(actor, LoginPage.USER_BY);
            WebWait.fill(actor, LoginPage.USER_BY, username);
            WebWait.fill(actor, LoginPage.PASSWORD_BY, password);
            if (expectsAlert) WebWait.clickAndRememberAlert(actor, LoginPage.SUBMIT_BY);
            else {
                WebWait.click(actor, LoginPage.SUBMIT_BY);
                WebWait.until(actor, driver -> {
                    try {
                        org.openqa.selenium.Alert alert = driver.switchTo().alert();
                        String message = alert.getText();
                        alert.accept();
                        throw new AssertionError("Inicio de sesion valido rechazado: " + message);
                    } catch (org.openqa.selenium.NoAlertPresentException ignored) {
                        org.openqa.selenium.WebElement welcome = driver.findElement(LoginPage.WELCOME_BY);
                        return welcome.isDisplayed() && ("Welcome " + username).equals(welcome.getText().trim());
                    }
                });
                WebWait.hidden(actor, LoginPage.MODAL_BY);
            }
        });
    }

}
