package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.InputStream;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties properties;

    @BeforeMethod
    public void setUp(){
        properties=new Properties();
        try{
            InputStream input=getClass().getClassLoader().getResourceAsStream("config.properties");
            if(input==null){
                throw new RuntimeException("Not Found");
            }
            properties.load(input);
            input.close();
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }

        String browser=properties.getProperty("browser");
        if(browser.equalsIgnoreCase("chrome")){
            driver=new ChromeDriver();
        }
        else{
            throw new RuntimeException("Unsupported Browser");
        }
        driver.manage().window().maximize();
        driver.get(properties.getProperty("url"));
    }


    @AfterMethod
    public void tearDown(){
        if(driver!=null){
           driver.quit();
        }
    }
}
