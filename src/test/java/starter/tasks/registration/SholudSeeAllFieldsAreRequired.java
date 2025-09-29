package starter.tasks.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.registration.RegisterForm;

public class SholudSeeAllFieldsAreRequired implements Task {

//No hay necesidad de crear constructor en este caso ya que sera la misma alerta

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(RegisterForm.ALERT_ALL_REQUIRED_FIELDS)
                        .text()
                        .contains("Por favor diligencie todos los campos")
        );

    }
}
