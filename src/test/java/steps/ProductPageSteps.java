package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ProductPage;

import static utils.DriverManager.getDriver;

public class ProductPageSteps {

    private ProductPage productPage;

    @Then("home page is displayed")
    public void home_page_is_displayed() {
        productPage=new ProductPage(getDriver());
    }

    @Then("validate login successful msg")
    public void validate_login_successful_msg() throws InterruptedException {
        Assert.assertEquals("Login Successfully", productPage.getLoginMessage());
        Thread.sleep(3000);
    }

    @When("user clicks on signUp")
    public void userClicksOnSignUp() {

    }
}
