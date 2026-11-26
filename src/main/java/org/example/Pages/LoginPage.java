package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginPage {
    private LoginPage() {}
    public static final By OPEN_BY = By.id("login2");
    public static final Target OPEN = Target.the("LoginPage: OPEN").located(OPEN_BY);
    public static final By USER_BY = By.id("loginusername");
    public static final Target USER = Target.the("LoginPage: USER").located(USER_BY);
    public static final By PASSWORD_BY = By.id("loginpassword");
    public static final Target PASSWORD = Target.the("LoginPage: PASSWORD").located(PASSWORD_BY);
    public static final By SUBMIT_BY = By.cssSelector("#logInModal button[onclick=\"logIn()\"]");
    public static final Target SUBMIT = Target.the("LoginPage: SUBMIT").located(SUBMIT_BY);
    public static final By MODAL_BY = By.id("logInModal");
    public static final Target MODAL = Target.the("LoginPage: MODAL").located(MODAL_BY);
    public static final By WELCOME_BY = By.id("nameofuser");
    public static final Target WELCOME = Target.the("LoginPage: WELCOME").located(WELCOME_BY);
    public static final By LOGOUT_BY = By.id("logout2");
    public static final Target LOGOUT = Target.the("LoginPage: LOGOUT").located(LOGOUT_BY);

}
