package stepdefinitions;

import hooks.ApplicationHooks;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;

public class InventorySteps {
    @Then("user should see the inventory page title {string}")
    public void verify_title(String title){
        String act_title= ApplicationHooks.driver.findElement(By.xpath("//span[@data-test='title']")).getText();
        Assert.assertEquals(title,act_title);
    }

    @Then("user should see {int} products")
    public void product_count(int count){
        int act_count=ApplicationHooks.driver.findElements(By.xpath("//div[@data-test='inventory_container']")).size();
        Assert.assertEquals(count,act_count);
    }

    @Then("user should see product names")
    public void prod_names() {
        int act_count = ApplicationHooks.driver.findElements(By.xpath("//*[@class=inventory_item_name]")).size();
        Assert.assertEquals(act_count, 6);
    }
}
