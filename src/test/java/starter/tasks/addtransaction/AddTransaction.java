package starter.tasks.addtransaction;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.addtransaction.AddTransactionPage;

//Manera 2 de usar una tarea o implementar interfaz
public class AddTransaction {

    public static Performable withInfo(String transactionDate, String transactionAmount, String transactionDescription){
        return Task.where("{0} adds a new transaction",
                Click.on(AddTransactionPage.buttonTransaction),
                Enter.theValue(transactionDate).into(AddTransactionPage.inputDate),
                Enter.theValue(transactionAmount).into(AddTransactionPage.inputAmount),
                Enter.theValue(transactionDescription).into(AddTransactionPage.inputDescription),
                Click.on(AddTransactionPage.buttonSave)
        );
    }
}
