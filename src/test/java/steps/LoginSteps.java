package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LandingPage;

import static utils.DriverManager.getDriver;
import static utils.PropertiesManager.getPropRef;

public class LoginSteps{

    private LandingPage landingPage;

    @Given("user navigates to landing page")
    public void user_navigates_to_landing_page() {
        landingPage=new LandingPage(getDriver());
        landingPage.goTo(getPropRef());
    }

    @When("user login with {string} and {string}")
    public void user_login_with_and(String username, String password) throws InterruptedException {
        landingPage.login(username,password);
    }


}
