package starter.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import starter.ui.addtransaction.AddTransactionPage;

//Se extrae información de UI para leer la información en el question
public class GetTransactionInfo {
    public static Question<String> getDescription() {
        return Question.about("transaction testing description").answeredBy(
                //No recibe target por tal razon se declara variable static String con el XPath en UI
                actor -> BrowseTheWeb.as(actor).textOf(AddTransactionPage.transactionTableXpath)
        );
    }
}
