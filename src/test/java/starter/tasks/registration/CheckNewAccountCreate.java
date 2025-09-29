package starter.tasks.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.ui.registration.SummaryPage;

public class CheckNewAccountCreate implements Task {
    private final String expectedName;
    private final String expectedLastName;

    //Constructor
    public CheckNewAccountCreate (String expectedName, String expectedLastName) {
        this.expectedName = expectedName;
        this.expectedLastName = expectedLastName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                //Cambio de ventana y de ahi abajo se ejecuta lo que este ahi
                Switch.toWindowTitled("Summary"),
                Ensure.that(SummaryPage.LABEL_NAME).text()
                        .containsIgnoringCase(expectedName),
                Ensure.that(SummaryPage.LABEL_LAST_NAME).text()
                        .containsIgnoringCase(expectedLastName)
        );
    }
}
