package stellarburgers.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class BaseUiTest {
    protected WebDriver driver;
    private ChromeDriverService driverService;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        // Метка браузера в Allure-отчёте
        Allure.label("browser", browser);

        ChromeOptions options = new ChromeOptions();

        if ("yandex".equalsIgnoreCase(browser)) {
            File driverDir = new File("target\\yandex-driver");
            if (!driverDir.exists()) {
                boolean created = driverDir.mkdirs();
                if (!created) {
                    throw new IllegalStateException("Не удалось создать папку: " + driverDir);
                }
            }

            WebDriverManager wdm = WebDriverManager.chromedriver()
                    .clearDriverCache()
                    .driverVersion("156.0.8078.80")
                    .cachePath(driverDir.getAbsolutePath());
            wdm.setup();

            String downloadedDriverPath = wdm.getDownloadedDriverPath();
            File driverFile = new File(downloadedDriverPath);

            if (!driverFile.exists()) {
                throw new IllegalStateException("Не найден chromedriver.exe по пути: " + downloadedDriverPath);
            }

            driverService = new ChromeDriverService.Builder()
                    .usingDriverExecutable(driverFile)
                    .build();

            String browserPath = System.getProperty("yandex.browser.binary");
            if (browserPath == null) {
                String[] candidates = {
                        "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe",
                        "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                        System.getProperty("user.home") + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe"
                };
                for (String path : candidates) {
                    if (new File(path).exists()) {
                        browserPath = path;
                        break;
                    }
                }
            }

            if (browserPath == null || !new File(browserPath).exists()) {
                throw new IllegalStateException(
                        "Не найден browser.exe Яндекс.Браузера. Укажи путь через -Dyandex.browser.binary=..."
                );
            }

            options.setBinary(browserPath);
        } else {
            WebDriverManager.chromedriver().setup();
        }

        if (driverService != null) {
            driver = new ChromeDriver(driverService, options);
        } else {
            driver = new ChromeDriver(options);
        }
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (driverService != null) {
            driverService.stop();
        }
    }
}