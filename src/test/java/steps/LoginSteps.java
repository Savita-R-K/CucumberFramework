package steps;

import hooks.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.LandingPage;
import pages.ProductPage;

public class LoginSteps extends BaseTest {
    LandingPage landingPage;
    ProductPage productPage;
    @Given("user navigates to landing page")
    public void user_navigates_to_landing_page() {
        landingPage=getLandingPage();
    }


    @When("user login with {string} and {string}")
    public void user_login_with_and(String username, String password) {
        productPage=landingPage.login(username,password);
    }

    @Then("home page is displayed")
    public void home_page_is_displayed() {

    }
    @Then("validate login successful msg")
    public void validate_login_successful_msg() {
        Assert.assertEquals("Login Successfully", productPage.getLoginMessage());
    }

    @When("user clicks on signUp")
    public void userClicksOnSignUp() {

    }
}
