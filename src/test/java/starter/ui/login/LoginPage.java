package starter.ui.login;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static Target inputUserName =Target.the("input username")
                    .located(By.id("username"));
    public static Target inputPassword =Target.the("input password")
            .located(By.id("password"));
    public static Target buttonLogIn =Target.the("login button")
            .located(By.xpath("//button[@class = 'btn btn-primary']"));

}
