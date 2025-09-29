import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.extern.log4j.Log4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.decorators.Decorated;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
@Log4j
public class DecoratedWebDriverTest {
    private static WebDriver driver;
    private static final Logger logger = LoggerFactory.getLogger(DecoratedWebDriverTest.class);


    @BeforeAll
    public static void setup() {
        FirstWrapper first = new FirstWrapper();
        SecondWrapper second = new SecondWrapper();

        // עוטפים את ChromeDriver פעמיים (עטיפה בתוך עטיפה)
        WebDriver base = new ChromeDriver();
        WebDriver decorated1 = first.decorate(base);
        WebDriver decorated2 = second.decorate(decorated1);

        driver = decorated2;
        //driver=new ChromeDriver();

    }

    @Test
    public void testExampleDomainTitle() {
        logger.info("test log");
        driver.get("https://example.com");
        String title = driver.getTitle();
        assertEquals("Example Domain", title);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(By.id("123")));        }
        catch (Exception e){
            System.out.println(e);
        }

    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
