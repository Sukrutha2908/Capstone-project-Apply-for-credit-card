package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private By shoppingCartLink = By.linkText("Shopping cart");
    private By termsCheckbox = By.id("termsofservice");
    private By checkoutButton = By.id("checkout");

    public void goToCart() {
        driver.findElement(shoppingCartLink).click();
    }

    public void agreeToTermsAndCheckout() {
        driver.findElement(termsCheckbox).click();
        driver.findElement(checkoutButton).click();
    }
}
