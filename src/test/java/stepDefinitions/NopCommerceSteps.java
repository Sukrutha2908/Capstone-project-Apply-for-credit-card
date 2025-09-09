package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pages.*;

import java.time.Duration;

public class NopCommerceSteps {
    WebDriver driver;
    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    ProductPage productPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    String email;
    String password = "Test@1234";

    @Given("I am on the NopCommerce home page")
    public void i_am_on_the_home_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");

        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @When("I register a new user")
    public void i_register_a_new_user() {
        homePage.clickRegister();
        email = "testuser" + System.currentTimeMillis() + "@mail.com";
        registerPage.registerUser(email, password);
        Assert.assertTrue(registerPage.getResultMessage().contains("Your registration completed"));
        homePage.clickLogout();
    }

    @When("I log in with the new user")
    public void i_log_in_with_the_new_user() {
        homePage.clickLogin();
        loginPage.login(email, password);
        Assert.assertTrue(homePage.isLogoutDisplayed());
    }

    @When("I add a book to the shopping cart")
    public void i_add_a_book_to_the_cart() {
        homePage.clickBooksCategory();
        productPage.selectFirstBook();   // ✅ new method
        productPage.addToCart();
        Assert.assertTrue(productPage.isAddedToCart());
    }


    @When("I checkout the order")
    public void i_checkout_the_order() {
        cartPage.goToCart();
        cartPage.agreeToTermsAndCheckout();

        checkoutPage.fillBillingAddress();
        checkoutPage.completeCheckout();
    }

    @Then("I should see the order confirmation message")
    public void i_should_see_order_confirmation() {
        Assert.assertTrue(checkoutPage.getOrderConfirmation().contains("successfully processed"));
        driver.quit();
    }
}