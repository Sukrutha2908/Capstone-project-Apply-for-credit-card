package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    private By existingAddressDropdown = By.id("billing-address-select");
    private By countryDropdown = By.id("BillingNewAddress_CountryId");
    private By stateDropdown = By.id("BillingNewAddress_StateProvinceId");
    private By cityField = By.id("BillingNewAddress_City");
    private By addressField = By.id("BillingNewAddress_Address1");
    private By zipCode = By.id("BillingNewAddress_ZipPostalCode");
    private By phoneNumber = By.id("BillingNewAddress_PhoneNumber");

    private By billingContinue = By.cssSelector("button.new-address-next-step-button, button.billing-address-next-step-button");
    private By shippingContinue = By.cssSelector("button.shipping-method-next-step-button");
    private By paymentMethodContinue = By.cssSelector("button.payment-method-next-step-button");
    private By paymentInfoContinue = By.cssSelector("button.payment-info-next-step-button");
    private By confirmOrder = By.cssSelector("button.confirm-order-next-step-button");

    private By orderConfirmation = By.cssSelector("div.section.order-completed");

    public void fillBillingAddress() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        if (driver.findElements(existingAddressDropdown).size() > 0) {
            // Case 1: Dropdown with existing address
            WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(existingAddressDropdown));
            Select select = new Select(dropdown);
            select.selectByIndex(0); // pick first saved address
            driver.findElement(billingContinue).click();
        } else {
            // Case 2: Fill new address
            WebElement country = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            new Select(country).selectByVisibleText("India");

            // Select state if available
            if (driver.findElements(stateDropdown).size() > 0) {
                Select stateSelect = new Select(driver.findElement(stateDropdown));
                try {
                    stateSelect.selectByVisibleText("Tamil Nadu");
                } catch (NoSuchElementException e) {
                    System.out.println("Tamil Nadu is not available in the dropdown.");
                }
            }


            driver.findElement(cityField).sendKeys("Chennai");
            driver.findElement(addressField).sendKeys("123 Test Street");
            driver.findElement(zipCode).sendKeys("600001");
            driver.findElement(phoneNumber).sendKeys("9876543210");

            driver.findElement(billingContinue).click();
        }
    }

    public void completeCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(shippingContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(paymentInfoContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrder)).click();
    }

    public String getOrderConfirmation() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderConfirmation))
                .getText();
    }
}