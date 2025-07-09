import co.verisoft.fw.utils.Waits;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.decorators.Decorated;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecoratedWebDriverTest {
    private static WebDriver driver;

    @BeforeAll
    public static void setup() {
        FirstWrapper first = new FirstWrapper();
        SecondWrapper second = new SecondWrapper();

// עוטפים את ChromeDriver פעמיים (עטיפה בתוך עטיפה)
        WebDriver base = new ChromeDriver();
        WebDriver decorated1 = first.decorate(base);
        WebDriver decorated2 = second.decorate(decorated1);

        driver = decorated2;
    }

    @Test
    public void testExampleDomainTitle() {
        driver.get("https://example.com");
        String title = driver.getTitle();
        assertEquals("Example Domain", title);
        Waits.elementToBeClickable(driver, 30, By.id("123"));
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
