package org.example.Tasks;

import net.serenitybdd.screenplay.*;
import org.example.Pages.RegisterPage;
import org.example.Utils.WebWait;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.equalTo;
import org.example.Questions.ResponseCode;

public final class RegisterAccount {
    private RegisterAccount() {}
    public static Performable with(String username, String password) {
        return Task.where("{0} prepara una cuenta de prueba", actor -> {
            WebWait.click(actor, RegisterPage.OPEN_BY);
            WebWait.visible(actor, RegisterPage.USER_BY);
            WebWait.fill(actor, RegisterPage.USER_BY, username);
            WebWait.fill(actor, RegisterPage.PASSWORD_BY, password);
            WebWait.clickAndRememberAlert(actor, RegisterPage.SUBMIT_BY);
            actor.should(seeThat("Resultado de registro", ResponseCode.alertMessage(), equalTo("Sign up successful.")));
            WebWait.hidden(actor, RegisterPage.MODAL_BY);
            actor.attemptsTo(NagivateHome.theHomePage());
            WebWait.visible(actor, org.example.Pages.LoginPage.OPEN_BY);
        });
    }

}
