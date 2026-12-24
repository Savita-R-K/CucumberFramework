package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

public class SignUpSteps {
    @Then("verify user is on sign up page")
    public void verifyUserIsOnSignUpPage() {
    }

    @When("user enters the details")
    public void userEntersTheDetails(DataTable dataTable) {
        List<String> signUpDetails=dataTable.asList();
        String username=signUpDetails.get(0);
        String lastname=signUpDetails.get(1);
        String email=signUpDetails.get(2);
        String mobNo=signUpDetails.get(3);
        String occupation=signUpDetails.get(4);
        String gender=signUpDetails.get(5);
        String password =signUpDetails.get(6);
        //wrong password for testing
        String confirmPassword =signUpDetails.get(7);


    }

    @And("clicks on signup button")
    public void clicksOnSignupButton() {


    }

    @Then("verify the user is registered")
    public void verifyTheUserIsRegistered() {
    }
}
