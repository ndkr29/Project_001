import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCases {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // If ChromeDriver is not in PATH, set system property
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void openGoogleTest() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
