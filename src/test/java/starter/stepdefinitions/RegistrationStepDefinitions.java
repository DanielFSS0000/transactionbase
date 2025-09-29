package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import starter.tasks.registration.CheckNewAccountCreate;
import starter.tasks.registration.DoNotSendAllRequiredInformation;
import starter.tasks.registration.RegisterUser;
import starter.tasks.registration.SholudSeeAllFieldsAreRequired;
import starter.ui.registration.RegisterPage;

import java.util.List;


public class RegistrationStepDefinitions {

    String expectedName = "";
    String expectedLastName = "";
    String expectedAge = "";
    String expectedCountry = "";
    String expectedEmail = "";


    @Given("{actor} wants to sign up in the application")
    public void wantsToSignUpInTheApplication(Actor actor) {
        actor.attemptsTo(
                //Para recibirPageObject BrowserOn
                Open.browserOn(new RegisterPage())
        );
    }
    @When("{actor} sends the required information to sign up")
    public void sendsRequiredInformationToSignUp(Actor actor, DataTable userInfo) {
        //Listas strings, cada fila es una lista de string

        List<List<String>> rows = userInfo.asLists(String.class);

        //Sacar las columnas por cada fila
        for (List<String> columns : rows) {
            expectedName = columns.get(0);
            expectedLastName = columns.get(1);
            expectedAge = columns.get(2);
            expectedEmail = columns.get(3);
            expectedCountry = columns.get(4);
        }
        //Instanciar tareas para no dejar los selectores o temas de alto nivel
        actor.attemptsTo(new RegisterUser(expectedName, expectedLastName, expectedAge, expectedCountry, expectedEmail));

    }

    @Then("{actor} should have a new account created")
    public void shouldHaveANewAccountCreated(Actor actor) {
        actor.attemptsTo(new CheckNewAccountCreate(expectedName, expectedLastName));
    }

    @When("{actor} does not send the required information")
    public void doesNotSendTheRequiredInformation(Actor actor) {
        actor.attemptsTo(new DoNotSendAllRequiredInformation(expectedName, expectedLastName));
    }

    @Then("{actor} should be told all fields are required")
    public void shouldBeToldAllFieldsAreRequired(Actor actor) {
        actor.attemptsTo(new SholudSeeAllFieldsAreRequired());
    }

}
