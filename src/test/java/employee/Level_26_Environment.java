package employee;

import core.BaseTest;
import model.Employee;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.PageGenerator;
import pageObjects.orangehrm.AddEmployeePO;
import pageObjects.orangehrm.DashboardPO;
import pageObjects.orangehrm.EmployeeListPO;
import pageObjects.orangehrm.LoginPO;
import pageObjects.orangehrm.editNavigation.PersonalDetailPO;
import utilities.IEnvironment;
import utilities.PropertiesConfig;

public class Level_26_Environment extends BaseTest {
    IEnvironment environment;


    @Parameters({"server","Browser"})
    @BeforeClass
    public void beforeClass(String serverName, String browserName){
        //propertiesConfig = PropertiesConfig.getProperties(server);
        ConfigFactory.setProperty("environment", serverName);

        environment = ConfigFactory.create(IEnvironment.class);
        driver = getBrowserDriver(environment.appUrl(), browserName);
        loginPage = PageGenerator.getPage(LoginPO.class, driver);

//        adminUsername = "oanhtt";
//        adminPassword = "Oanh222$$$";
        employeeID = String.valueOf(getRandomNumber());

        loginPage.enterToTextboxByLabel(driver, "Username", environment.appUser());
        loginPage.enterToTextboxByLabel(driver, "Password", environment.appPassword());
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(dashboardPage.isDashboardHeaderDisplayed());
        dashboardPage.sleepInSecond(2);

        verifyTrue(dashboardPage.isModuleByTextInMenuItemDisplayed(driver, "Dashboard"));

    }

    @Test
    public void Employee_01_NewEmployee(){
        dashboardPage.clickToModuleByTextInMenuItem(driver, "PIM");
        employeeListPOPage = PageGenerator.getPage(EmployeeListPO.class, driver);
        verifyTrue(employeeListPOPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(employeeListPOPage.isPIMHeaderDisplayed());
        employeeListPOPage.clickToButtonByText(driver, "Add");
        addEmployeePage = PageGenerator.getPage(AddEmployeePO.class, driver);
        verifyTrue(addEmployeePage.isLoadingSpinnerDisappear(driver));


    }





    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
    private WebDriver driver;
    private LoginPO loginPage;
    //private Employee employeeData;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPOPage;
    private PersonalDetailPO personalDetailPage;
    private AddEmployeePO addEmployeePage;

    String employeeID, adminUsername, adminPassword, employeeUsername, employeePassword, employeeEmail;
    private PropertiesConfig propertiesConfig;


}
