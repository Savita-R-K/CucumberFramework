package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends AbstractComponent {

    public CartPage(WebDriver driver){
        super(driver);
    }

    @FindBy(css = ".cart h3")
    List<WebElement> cartItems;

    @FindBy(css = ".totalRow button")
    WebElement checkoutBtn;

    public List<WebElement> getCartItems(){
        return cartItems;
    }

    public boolean assertCartItem(String prodName){
        return getCartItems().stream().anyMatch(webElement -> webElement.getText().equals(prodName));
    }

    public void navigateToCheckoutPage() {
        jsClick(checkoutBtn);
    }
}
