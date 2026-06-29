package core;


//import org.apache.logging.log4j.Logger;
//import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumDriverLogLevel;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.*;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;



public class BaseTest {
    private WebDriver driver;
//    protected final Logger log;
//
//    public BaseTest() {
//        this.log = LogManager.getLogger(getClass());
//    }


    protected WebDriver getBrowserDriver(String browserName) {
        BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
        switch (browserList) {
            case CHROME:
                driver = new ChromeDriver();
                break;
            case FIREFOX:
                driver = new FirefoxDriver();
                break;
            case EDGE:
                driver = new EdgeDriver();
                break;
            default:
                throw new RuntimeException("Browser name is not valid!!");
        }


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalConstants.LONG_TIMEOUT));
        //driver.manage().window().maximize();
        return driver;

    }

    public WebDriver getDriver(){
        return this.driver;
    }

    protected WebDriver getBrowserDriver(String browserName, String url) {
        BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
        Path path = null;
        File extensionFilePath = null;
        switch (browserList) {
            case CHROME:
//                ChromeOptions chromeOptions = new ChromeOptions();
//                path = Paths.get(GlobalConstants.BROWSER_EXTENSION_PATH + "WappalyzerChrome.crx");
//                extensionFilePath = new File(path.toUri());
//                chromeOptions.addExtensions(extensionFilePath);
//                driver = new ChromeDriver(chromeOptions);
//                ChromeDriverService cService = new ChromeDriverService.Builder()
//                        .withLogOutput(System.out).withLogFile(new File(GlobalConstants.BROWSER_LOG_PATH + "ChromeLog.log")).build();
//                driver = new ChromeDriver(cService);
//                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, GlobalConstants.BROWSER_LOG_PATH + "ChromePropertyLog.log");
//                ChromeDriverService cService = new ChromeDriverService.Builder().withLogLevel(ChromiumDriverLogLevel.DEBUG).build();
//                driver = new ChromeDriver(cService);
                ChromeOptions cOptions = new ChromeOptions();
//                cOptions.addArguments("--lang=vi");
//                  cOptions.addArguments("--disable-geolocation");
                Map<String, Object> prefs = new HashMap<String, Object>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                cOptions.setExperimentalOption("prefs", prefs);
                cOptions.setExperimentalOption("useAutomationExtension", false);
                cOptions.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
                driver = new ChromeDriver(cOptions);
                break;
            case FIREFOX:
//                driver = new FirefoxDriver();
//                path = Paths.get(GlobalConstants.BROWSER_EXTENSION_PATH + "WappalyzerFirefox.xpi");
//                FirefoxDriver ffDriver = (FirefoxDriver) driver;
//                ffDriver.installExtension(path);
//                driver = ffDriver;
//                FirefoxDriverService fService = new GeckoDriverService.Builder()
//                        .withLogOutput(System.out).withLogFile(new File(GlobalConstants.BROWSER_LOG_PATH + "FirefoxLog.log")).build();
//                driver = new FirefoxDriver(fService);
//                System.setProperty(GeckoDriverService.GECKO_DRIVER_LOG_PROPERTY, GlobalConstants.BROWSER_LOG_PATH + "FirefoxPropertyLog.log");
//                FirefoxDriverService fService = new GeckoDriverService.Builder().withLogLevel(FirefoxDriverLogLevel.DEBUG).build();
//                driver = new FirefoxDriver(fService);
                  FirefoxOptions fOptions = new FirefoxOptions();
//                  fOptions.addPreference("intl.accept_languages", "vi-vn,vi");
                    fOptions.addPreference("geo.enabled", false);
                    fOptions.addPreference("geo.provider.use_corelocation", false);
                  driver = new FirefoxDriver(fOptions);
                break;
            case EDGE:
//                EdgeOptions edgeOptions = new EdgeOptions();
//                path = Paths.get(GlobalConstants.BROWSER_EXTENSION_PATH + "WappalyzerEdge.crx");
//                extensionFilePath = new File(path.toUri());
//                edgeOptions.addExtensions(extensionFilePath);
//                driver = new EdgeDriver(edgeOptions);
//                EdgeDriverService eService = new EdgeDriverService.Builder()
//                        .withLogOutput(System.out).withLogFile(new File(GlobalConstants.BROWSER_LOG_PATH + "EdgeLog.log")).build();
//                driver = new EdgeDriver(eService);

//                System.setProperty(EdgeDriverService.EDGE_DRIVER_LOG_PROPERTY, GlobalConstants.BROWSER_LOG_PATH + "EdgePropertyLog.log");
//                EdgeDriverService eService = new EdgeDriverService.Builder().withLoglevel(ChromiumDriverLogLevel.DEBUG).build();
//                driver = new EdgeDriver(eService);
                  EdgeOptions eOptions = new EdgeOptions();
//                  eOptions.addArguments("--lang.vi");
//                  eOptions.setAcceptInsecureCerts(true);
//                    eOptions.addArguments("--disable-geolocation");
                Map<String, Object> edgePref = new HashMap<String, Object>();
                edgePref.put("credentials_enable_service", false);
                edgePref.put("profile.password_manager_enabled", false);
                eOptions.setExperimentalOption("prefs", edgePref);
                eOptions.setExperimentalOption("useAutomationExtension", false);
                eOptions.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
                  driver = new EdgeDriver(eOptions);
                break;
            case HEAD_CHROME:
                ChromeOptions chromeHeadOptions = new ChromeOptions();
                chromeHeadOptions.addArguments("--headless");
                chromeHeadOptions.addArguments("window-size=1920x1080");
                driver = new ChromeDriver(chromeHeadOptions);
                break;
            case HEAD_FIREFOX:
                FirefoxOptions firefoxHeadOptions = new FirefoxOptions();
                firefoxHeadOptions.addArguments("-headless");
                firefoxHeadOptions.addArguments("window-size=1920x1080");
                driver = new FirefoxDriver(firefoxHeadOptions);
                break;
            case HEAD_EDGE:
                EdgeOptions edgeHeadOptions = new EdgeOptions();
                edgeHeadOptions.addArguments("-headless");
                edgeHeadOptions.addArguments("window-size=1920x1080");
                driver = new EdgeDriver(edgeHeadOptions);
                break;
            default:
                throw new RuntimeException("Browser name is not valid!!");
        }
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        //driver.manage().window().maximize();
        driver.get(url);
        //log.info("============ INIT BROWSER & DRIVER ============");
        return driver;
    }
    protected void closeBrowser(){
        String cmd = null;
        try {
            String osName = GlobalConstants.OS_NAME.toLowerCase();

            String driverInstanceName = driver.toString().toLowerCase();

            String browserDriverName = null;

            if (driverInstanceName.contains("chrome")) {
                browserDriverName = "chromedriver";
            } else if (driverInstanceName.contains("firefox")) {
                browserDriverName = "geckodriver";
            } else if (driverInstanceName.contains("edge")) {
                browserDriverName = "msedgedriver";
            } else {
                throw new RuntimeException("Driver instance is not support.");
            }

            if (osName.contains("window")) {
                cmd = "taskkill /F /FI \"IMAGENAME eq " + browserDriverName + "*\"";
            } else {
                cmd = "pkill " + browserDriverName;
            }

            if (driver != null) {
                driver.manage().deleteAllCookies();
                driver.quit();
            }
        } catch (Exception e) {
            e.getMessage();
        } finally {
            try {
                Process process = Runtime.getRuntime().exec(cmd);
                process.waitFor();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //log.info("============ CLOSE BROWSER & DRIVER ============");
    }

    protected void closeBrowser(WebDriver driver){
        if (null != driver){
            driver.quit();
        }
        //log.info("============ CLOSE BROWSER & DRIVER ============");

    }
    protected int getRandomNumber(){
        return new Random().nextInt(999);
    }

    protected boolean verifyTrue(boolean condition) {
        boolean pass = true;
        try {
            Assert.assertTrue(condition);
            //log.info("------------------ PASSED ------------------");
        } catch (Throwable e) {
            pass = false;

            VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
            Reporter.getCurrentTestResult().setThrowable(e);
            //log.info("------------------ FAILED ------------------");
        }
        return pass;
    }

    protected boolean verifyFalse(boolean condition) {
        boolean pass = true;
        try {
            Assert.assertFalse(condition);
           // log.info("------------------ PASSED ------------------");
        } catch (Throwable e) {
            pass = false;
            VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
            Reporter.getCurrentTestResult().setThrowable(e);
           // log.info("------------------ FAILED ------------------");
        }
        return pass;
    }

    protected boolean verifyEquals(Object actual, Object expected) {
        boolean pass = true;
        try {
            Assert.assertEquals(actual, expected);
            //log.info("------------------ PASSED ------------------");
        } catch (Throwable e) {
            pass = false;
            VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
            Reporter.getCurrentTestResult().setThrowable(e);
            //log.info("------------------ FAILED ------------------");
        }
        return pass;
    }

    protected boolean verifyNotEquals(Object actual, Object expected) {
        boolean pass = true;
        try {
            Assert.assertNotEquals(actual, expected);
            //log.info("------------------ PASSED ------------------");
        } catch (Throwable e) {
            pass = false;
            VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
            Reporter.getCurrentTestResult().setThrowable(e);
            //log.info("------------------ FAILED ------------------");
        }
        return pass;
    }
//
//    protected void takeScreenshot(){
//        String base64Screenshot = "data:image/png;base64," + ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
//        ExtentManager.getTest().log(LogStatus.INFO, "Test Failed", ExtentManager.getTest().addBase64ScreenShot(base64Screenshot));
//    }

    @BeforeSuite
    public void deleteFileInReport() {
        deleteAllFileInFolder("htmlAllure");
    }

    public void deleteAllFileInFolder(String folderName) {
        try {
            String pathFolderDownload = GlobalConstants.PROJECT_PATH + File.separator + folderName;
            File file = new File(pathFolderDownload);
            File[] listOfFiles = file.listFiles();
            if (listOfFiles.length != 0) {
                for (int i = 0; i < listOfFiles.length; i++) {
                    if (listOfFiles[i].isFile() && !listOfFiles[i].getName().equals("environment.properties")) {
                        new File(listOfFiles[i].toString()).delete();
                    }
                }
            }
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
    }
}
