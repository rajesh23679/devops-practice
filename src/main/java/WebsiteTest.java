import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class WebsiteTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver",
            "/usr/local/bin/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.setBinary("/usr/bin/google-chrome");
        options.addArguments("--headless=new",
            "--disable-dev-shm-usage");

        options.addArguments("--user-data-dir=" + System.getProperty("user.home") + "/snap/chromium/common/selenium-" + System.nanoTime());
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get(args.length > 0 ? args[0] :
                "http://localhost:8082");

            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

            wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("About Us"))).click();

            String text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.tagName("body"))).getText();

            if (!text.contains("This is about page.")) {
                throw new AssertionError("About page verification failed");
            }

            System.out.println("SELENIUM TEST PASSED");
            System.out.println("About Us page verified successfully");
        } finally {
            driver.quit();
        }
    }
}
