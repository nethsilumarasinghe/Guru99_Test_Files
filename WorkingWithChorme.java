package selenium.scripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WorkingWithChorme {
	ChromeDriver driver;
    String url = "http://demo.guru99.com";
    
    public void setupBrowser() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\LENOVO\\OneDrive\\Documents\\QA\\Guru99 Banking\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        driver = new ChromeDriver(options);
        driver.get(url);
        driver.manage().window().maximize();
    }

    public void getTitle() {
        String pageTitle = this.driver.getTitle();
        System.out.println("Title of the page -- " + pageTitle);
    }
    
    public void close() {
        this.driver.close();
        this.driver.quit();
    }

    public static void main(String[] args) {
        WorkingWithChorme chrome = new WorkingWithChorme();
        chrome.setupBrowser();
        chrome.getTitle();
        chrome.close();
    }

}
