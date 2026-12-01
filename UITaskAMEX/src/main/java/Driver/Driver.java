package Driver;

import POM.Base;
import Util.CustomEventListener;
import Util.LimitedBrowserException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.events.EventFiringWebDriver;

import java.util.HashMap;
import java.util.Map;

public class Driver {

    private static WebDriver driver;

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        return options;
    }

    public static WebDriver getDriver(){
        if (driver == null){
            String browserName = Base.properties.getProperty("browser");
            if(browserName.equalsIgnoreCase("chrome")){
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions());
            }else if (browserName.equalsIgnoreCase("firefox")){
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
            }else {
                throw new LimitedBrowserException("Please choose a browser between Chrome and Firefox!");
            }
        }

        String listener = Base.properties.getProperty("listener");
        if(listener.equalsIgnoreCase("on")){
            EventFiringWebDriver eventDriver = new EventFiringWebDriver(driver);
            CustomEventListener eventListener = new CustomEventListener();
            eventDriver.register(eventListener);
            return driver = eventDriver;
        }else if (listener.equalsIgnoreCase("off")){
            return driver;
        }else{
            quitDriver();
            throw new IllegalArgumentException("Please type between \"on\" and \"off\"");
        }
    }

    public static void quitDriver(){
        if (driver != null){
            driver.quit();
            driver = null;
        }
    }

    private Driver(){}
}
