package employee;

import core.BasePage;
import core.BaseTest;
import org.openqa.selenium.Dimension;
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
import pageObjects.orangehrm.AddEmployeePO;
import pageObjects.orangehrm.DashboardPO;
import pageObjects.orangehrm.EmployeeListPO;
import pageObjects.orangehrm.LoginPO;
import pageObjects.orangehrm.editNavigation.ContactDetailPO;
import pageObjects.orangehrm.editNavigation.DependentsPO;
import pageObjects.orangehrm.editNavigation.JobPO;
import pageObjects.orangehrm.editNavigation.PersonalDetailPO;

import java.io.IOException;

public class Level_23_Browser_Config extends BaseTest {
    private WebDriver driver;
    private BasePage basePage = BasePage.getBasePage();
    private LoginPO loginPage;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPOPage;
    private PersonalDetailPO personalDetailPage;
    private AddEmployeePO addEmployeePage;
    private ContactDetailPO contactDetailPage;
    private DependentsPO dependentPage;
    private JobPO jobPage;
    String employeeFirstName, employeeLastName, fullName, employeeUsername, employeePassword, employeeID, adminUsername, adminPassword;



    @Parameters({"Browser","Url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName, url);

        loginPage = PageGenerator.getPage(LoginPO.class, driver);

        adminUsername = "oanhtt";
        adminPassword = "Oanh222$$$";

        loginPage.enterToTextboxByLabel(driver, "Username", adminUsername);
        loginPage.enterToTextboxByLabel(driver, "Password", adminPassword);
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));

    }

    @Test
    public void Employee_01_NewEmployee(){

    }

    @Test
    public void Employee_02_UploadAvatar(){

    }

    @Test
    public void Employee_03_EditPersonalDetails(){

    }

    @Test
    public void Employee_04_ContactDetails(){


    }

    @Test
    public void Employee_05_EmergencylDetails(){


    }

    @Test
    public void Employee_06_Dependents(){

    }

    @Test
    public void Employee_07_Jobs(){


    }

    @Test
    public void Employee_08_Salary(){

    }

    @Test
    public void Employee_09_Tax(){

    }

    @Test
    public void Employee_10_Qualification(){

    }

    @Test
    public void Employee_11_Search(){


    }


    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
