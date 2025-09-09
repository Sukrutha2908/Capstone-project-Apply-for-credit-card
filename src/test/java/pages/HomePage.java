package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private By registerLink = By.linkText("Register");
    private By loginLink = By.linkText("Log in");
    private By logoutLink = By.linkText("Log out");
    private By booksCategory = By.linkText("Books");

    public void clickRegister() {
        driver.findElement(registerLink).click();
    }

    public void clickLogin() {
        driver.findElement(loginLink).click();
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click();
    }

    public void clickBooksCategory() {
        driver.findElement(booksCategory).click();
    }

    public boolean isLogoutDisplayed() {
        return driver.findElement(logoutLink).isDisplayed();
    }
}
