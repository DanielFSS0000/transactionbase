package starter.tasks.addtransaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.questions.GetTransactionInfo;
import starter.ui.addtransaction.AddTransactionPage;

public class CheckNewTransactionWasAdded implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                //Invoco mi questions
                Ensure.that(GetTransactionInfo.getDescription()).contains("transaction testing description"),
                Ensure.that(AddTransactionPage.transactionTable).text().contains("500")
        );
    }
}
