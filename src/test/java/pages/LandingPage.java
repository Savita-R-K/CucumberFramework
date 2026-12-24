package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Properties;

public class LandingPage extends AbstractComponent {

    @FindBy(id="userEmail")
    WebElement usernameField;

    @FindBy(id="userPassword")
    WebElement passwordField;

    @FindBy(css="input[type='submit']")
    WebElement loginBtn;

    public void login(String username, String password) {
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginBtn.click();
    }

    public void goTo(Properties prop) {
        String url = System.getProperty("url");
        if (url == null || url.isEmpty()) {
            url = prop.getProperty("url");
        }
        driver.get(url);
    }
}