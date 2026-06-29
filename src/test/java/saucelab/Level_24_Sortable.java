package saucelab;

import core.BasePage;
import core.BaseTest;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.saucelab.LoginPO;
import pageObjects.saucelab.ProductPO;

public class Level_24_Sortable extends BaseTest {
    private WebDriver driver;
    private BasePage basePage = BasePage.getBasePage();
    private LoginPO loginPage;
    private ProductPO productPage;


    @Parameters({"browser","url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName, url);

        loginPage = PageGenerator.getPage(LoginPO.class, driver);
        productPage = loginPage.loginToSauce("standard_user", "secret_sauce");


    }

    @Test
    public void Sort_01_Name(){
        productPage.sortBy("Name (A to Z)");
        verifyEquals(productPage.getSortItemSelected(),"Name (A to Z)");

        verifyTrue(productPage.isProductNameSortByAscending());
        productPage.sortBy("Name (Z to A)");
        verifyEquals(productPage.getSortItemSelected(),"Name (Z to A)");

        verifyTrue(productPage.isProductNameSortByDescending());

    }

    @Test
    public void Sort_02_UI(){
        productPage.sortBy("Price (low to high)");
        verifyEquals(productPage.getSortItemSelected(),"Price (low to high)");

        verifyTrue(productPage.isProductPriceSortByAscending());

        productPage.sortBy("Price (high to low)");
        verifyEquals(productPage.getSortItemSelected(),"Price (high to low)");
        verifyTrue(productPage.isProductNamPriceSortByDescending());

    }



    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
