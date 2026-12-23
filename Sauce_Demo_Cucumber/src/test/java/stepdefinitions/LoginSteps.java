package stepdefinitions;

import hooks.ApplicationHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {
    @Given("user on the sauceDemo Website")
    public void user_login(){
        ApplicationHooks.driver.get("https://www.saucedemo.com/");
    }

    @When("enter the username {string} and password {string}")
    public void Valid_user(String username,String password){
        ApplicationHooks.driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
        ApplicationHooks.driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
    }

    @And("user click on the login button")
    public void login_button(){
        ApplicationHooks.driver.findElement(By.xpath("//input[@data-test='login-button']")).click();
    }

    @Then("user enter into the Inventory page")
    public void Inventory_page(){
        String currurl=ApplicationHooks.driver.getCurrentUrl();
        Assert.assertTrue("url is not found", currurl.contains("inventory.html"));
    }

    @Then("user should not enter into the Inventory page")
    public void No_Inventory_page(){
        String currurl=ApplicationHooks.driver.getCurrentUrl();
        Assert.assertFalse(currurl.contains("inventory.html"));
    }

    @Then("user should see error message {string}")
    public void verify_message(String err){
        WebDriverWait wait=new WebDriverWait(ApplicationHooks.driver, Duration.ofSeconds(10));
        String act_err=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@data-test='error']"))).getText();
        Assert.assertEquals(err,act_err);
    }

}
