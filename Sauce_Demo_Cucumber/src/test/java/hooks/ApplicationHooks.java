package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ApplicationHooks {

    public static WebDriver driver;
    public static WebDriverWait wait;
    @Before
    public void run(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

//    @After
//    public void tearDown(){
//        driver.close();
//    }
    @After
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(500);
            driver.quit();
        }
    }
}
