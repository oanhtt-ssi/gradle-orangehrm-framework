package employee;

import core.BasePage;
import core.BaseTest;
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
import pageObjects.orangehrm.editNavigation.ContactDetailPO;
import pageObjects.orangehrm.editNavigation.DependentsPO;
import pageObjects.orangehrm.editNavigation.JobPO;
import pageObjects.orangehrm.editNavigation.PersonalDetailPO;
import testdata.orangehrm.EmployeeData;
import utilities.DataConfig;
import utilities.DataConfigNet;

public class Level_25_Data_Test_III_Static extends BaseTest {
    private WebDriver driver;
    private BasePage basePage = BasePage.getBasePage();
    private LoginPO loginPage;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPOPage;
    private PersonalDetailPO personalDetailPage;
    private AddEmployeePO addEmployeePage;
    private DataConfig dataConfig;
    private DataConfigNet dataConfigNet;
    private ContactDetailPO contactDetailPage;
    private DependentsPO dependentPage;
    private JobPO jobPage;
    String employeeID;

    @Parameters({"Browser","Url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName, url);

        loginPage = PageGenerator.getPage(LoginPO.class, driver);
        //dataConfig = DataConfig.getData();
        dataConfigNet = DataConfigNet.getData();

        employeeID = String.valueOf(getRandomNumber());

        loginPage.enterToTextboxByLabel(driver, "Username", EmployeeData.ADMIN_USERNAME);
        loginPage.enterToTextboxByLabel(driver, "Password", EmployeeData.ADMIN_PASSWORD);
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

        addEmployeePage.enterToTextboxByName(driver, "firstName",EmployeeData.NewEmployee.FIRST_NAME);
        addEmployeePage.enterToTextboxByName(driver, "lastName",EmployeeData.NewEmployee.LAST_NAME);
        addEmployeePage.enterToTextboxByLabel(driver, "Employee Id", employeeID);

        addEmployeePage.clickToCreateLoginDetailsCheckbox();
        addEmployeePage.sleepInSecond(2);

        addEmployeePage.enterToUserNameTextbox(EmployeeData.NewEmployee.USER_NAME);
        addEmployeePage.enterToPasswordTextbox(EmployeeData.NewEmployee.PASSWORD);
        addEmployeePage.enterToConfirmPasswordTextbox(EmployeeData.NewEmployee.PASSWORD);


        addEmployeePage.clickToButtonByText(driver, "Save");
        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyTrue(personalDetailPage.isToastMessageDisplayed(driver, "Successfully Saved"));

        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));
        personalDetailPage.sleepInSecond(2);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), EmployeeData.NewEmployee.FIRST_NAME);
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), EmployeeData.NewEmployee.LAST_NAME);
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);

        //Logout
        loginPage = personalDetailPage.clickLogoutOnTopMenu(driver);

        // Login lai bang quyen Employee vua tao ra
        loginPage.enterToTextboxByLabel(driver, "Username", EmployeeData.NewEmployee.USER_NAME);
        loginPage.enterToTextboxByLabel(driver, "Password", EmployeeData.NewEmployee.PASSWORD);
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(dashboardPage.isDashboardHeaderDisplayed());
        dashboardPage.sleepInSecond(2);

        verifyTrue(dashboardPage.isModuleByTextInMenuItemDisplayed(driver, "My Info"));

        dashboardPage.clickToModuleByTextInMenuItem(driver, "My Info");

        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), EmployeeData.NewEmployee.FIRST_NAME);
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), EmployeeData.NewEmployee.LAST_NAME);
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);


    }





    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
