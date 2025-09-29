package starter.ui.addtransaction;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AddTransactionPage {
    public static Target buttonTransaction = Target.the("Add transaction button")
            .locatedBy("//button[@data-toggle='modal']");

    public static Target inputDate = Target.the("Input date")
            .locatedBy("//input[@type='date']");

    public static Target inputAmount = Target.the("Input amount")
            .located(By.id("amount"));

    public static Target inputDescription = Target.the("Input description")
            .located(By.id("description"));
    public static Target buttonSave = Target.the("Button save transaction")
            .located(By.xpath("//button[contains(.,'Guardar')]"));

    public static Target transactionTable = Target.the("Transactions table")
            .located(By.xpath("//tbody[@id='transactions-list']"));

    public static  String transactionTableXpath = ("//tbody[@id='transactions-list']");

}
