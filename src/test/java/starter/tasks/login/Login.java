package starter.tasks.login;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import starter.ui.login.LoginPage;

public class Login implements Task {
    private final String userName;
    private final String password;

    public Login(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(this.userName).into(LoginPage.inputUserName),
                Enter.theValue(this.password).into(LoginPage.inputPassword),
                //el . se usa con contains para reemplazar el text()
                Click.on(LoginPage.buttonLogIn)
        );
    }
}
