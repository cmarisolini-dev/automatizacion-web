package org.example.Questions;

import net.serenitybdd.screenplay.Question;
import org.example.Pages.LoginPage;
import org.example.Utils.WebWait;

public final class LoginStatus {
    private LoginStatus() {}
    public static Question<String> welcome() { return actor -> WebWait.text(actor, LoginPage.WELCOME_BY); }
    public static Question<Boolean> guest() {
        return actor -> WebWait.driver(actor).findElement(LoginPage.OPEN_BY).isDisplayed()
            && !WebWait.driver(actor).findElement(LoginPage.WELCOME_BY).isDisplayed()
            && !WebWait.driver(actor).findElement(LoginPage.LOGOUT_BY).isDisplayed();
    }

}
