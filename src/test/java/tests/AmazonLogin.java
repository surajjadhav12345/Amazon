package tests;

import base.BaseTest;
import utils.ExcelUtils;
import pages.AmazonLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonLogin extends BaseTest {

    @Test
    public void loginToAmazon() throws Exception {
        test = extent.createTest("Amazon Login Test");

        String[] credentials = ExcelUtils.getCredentials(
            "C:/Users/Admin/eclipse-workspace/KomalSelenium/src/main/resources/credentials.xlsx", 1);
        String username = credentials[0];
        String password = credentials[1];

        driver.get("https://www.amazon.in/");
        test.info("Navigated to Amazon");

        AmazonLoginPage loginPage = new AmazonLoginPage(driver);

        loginPage.clickAccountList();
        loginPage.enterEmail(username);
        loginPage.clickContinue();

        Assert.assertTrue(loginPage.isPasswordFieldVisible(), "Password field should be visible");
        loginPage.enterPassword(password);
        loginPage.clickSignIn();

        test.pass("Login steps executed successfully");
    }
}