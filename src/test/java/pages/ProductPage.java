package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    private By firstBook = By.cssSelector(".product-item h2 a");
    private By addToCartButton = By.cssSelector("button[id*='add-to-cart-button']");
    private By successMsg = By.cssSelector("div.bar-notification.success");

    public void selectFirstBook() {
        driver.findElement(firstBook).click();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public boolean isAddedToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String msg = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(successMsg))
                .getText();
        return msg.contains("The product has been added");
    }
}
