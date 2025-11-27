package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonLoginPage {
    private WebDriver driver;

    // Locators with @FindBy
    @FindBy(xpath = "//*[@id='nav-link-accountList-nav-line-1']")
    private WebElement accountList;

    @FindBy(xpath = "//*[@id='ap_email_login']")
    private WebElement emailField;

    @FindBy(xpath = "//*[@class='a-button-input']")
    private WebElement continueButton;

    @FindBy(xpath = "//input[@id='ap_password']")
    private WebElement passwordField;

    @FindBy(xpath = "//*[@id='signInSubmit']")
    private WebElement signInButton;

    // Constructor initializes elements
    public AmazonLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void clickAccountList() {
        accountList.click();
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void clickContinue() {
        continueButton.click();
    }

    public boolean isPasswordFieldVisible() {
        return passwordField.isDisplayed();
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickSignIn() {
        signInButton.click();
    }
}