package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends AbstractComponent {

    public ConfirmationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(css = ".hero-primary")
    WebElement confirmationMsg;
    @FindBy(xpath = "//label[@class='ng-star-inserted']")
    WebElement orderIDString;

    public String assertMsg() {
        return confirmationMsg.getText();
    }

    public String grabOrderID(){
        return orderIDString.getText().trim().split(" ")[1];
    }
}