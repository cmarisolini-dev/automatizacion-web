package org.example.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class RegisterPage {
    private RegisterPage() {}
    public static final By OPEN_BY = By.id("signin2");
    public static final Target OPEN = Target.the("RegisterPage: OPEN").located(OPEN_BY);
    public static final By USER_BY = By.id("sign-username");
    public static final Target USER = Target.the("RegisterPage: USER").located(USER_BY);
    public static final By PASSWORD_BY = By.id("sign-password");
    public static final Target PASSWORD = Target.the("RegisterPage: PASSWORD").located(PASSWORD_BY);
    public static final By SUBMIT_BY = By.xpath("//button[normalize-space()='Sign up']");
    public static final Target SUBMIT = Target.the("RegisterPage: SUBMIT").located(SUBMIT_BY);
    public static final By MODAL_BY = By.id("signInModal");
    public static final Target MODAL = Target.the("RegisterPage: MODAL").located(MODAL_BY);

}
