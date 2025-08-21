package selenium.guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WorkingWithGuru99 {
	ChromeDriver driver;
    String url = "http://demo.guru99.com/V4";

    @BeforeClass
    public void setupBrowser() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\LENOVO\\OneDrive\\Documents\\QA\\Guru99 Banking\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        
        driver = new ChromeDriver(options);
        driver.get(url);
        driver.manage().window().maximize();
    }
    
    @AfterClass
    public void shutdown() {
        driver.close();
        driver.quit();
    }

    @Test(priority = 1)
    public void verifyPageTitle() {
        String expectedPageTitle = "Guru99 Bank Home Page";
        String actualPageTitle = driver.getTitle();
        Assert.assertEquals(actualPageTitle, expectedPageTitle);
    }
    
    @Test(priority = 2)
    public void login() {
        WebElement userIdInput = driver.findElement(By.name("uid"));
        WebElement passwordInput = driver.findElement(By.name("password"));
        WebElement loginButton = driver.findElement(By.name("btnLogin"));
        userIdInput.sendKeys("mngr600801");
        passwordInput.sendKeys("pass123!!!");
        loginButton.click();

        String expectedAuthenticatedHomePageTitle = "Guru99 Bank Manager HomePage";
        String actualPageTitle = driver.getTitle();

        Assert.assertEquals(actualPageTitle, expectedAuthenticatedHomePageTitle);
    }
    
    @Test(priority = 3)
    public void addCustomer() {
        driver.findElement(By.linkText("New Customer")).click();
        driver.findElement(By.xpath("//input[@value='f']")).click();
        driver.findElement(By.name("name")).sendKeys("Adem Hassine");
        driver.findElement(By.name("dob")).sendKeys("06/09/2024");
        driver.findElement(By.name("addr")).sendKeys("San Francisco");
        driver.findElement(By.name("city")).sendKeys("Sousse");
        driver.findElement(By.name("state")).sendKeys("Sahloul");
        driver.findElement(By.name("pinno")).sendKeys("504512");
        driver.findElement(By.name("telephoneno")).sendKeys("+21612345678");
        driver.findElement(By.name("emailid")).sendKeys("testing" + System.currentTimeMillis() + "@draft.com");
        driver.findElement(By.name("password")).sendKeys("azertyuiop");
        driver.findElement(By.name("sub")).click();

        WebElement customerIdValue = driver.findElement(By.xpath("//table/tbody/tr[4]/td[2]"));
        Assert.assertNotNull(customerIdValue);

        System.out.println(customerIdValue.getText());
    }
    
    

}
