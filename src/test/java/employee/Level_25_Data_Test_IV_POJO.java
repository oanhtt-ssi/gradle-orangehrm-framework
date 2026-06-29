package employee;

import core.BaseTest;
import core.GlobalConstants;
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
import testdata.orangehrm.EmployeeData;
import testdata.orangehrm.Employee_Data;

public class Level_25_Data_Test_IV_POJO extends BaseTest {


    @Parameters({"Browser","Url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName, url);
        employeeData = Employee_Data.getEmployeeData();

        loginPage = PageGenerator.getPage(LoginPO.class, driver);
        employeeID = String.valueOf(getRandomNumber());
        employeeData.setFirstName("Mariah");
        employeeData.setLastName("Carey");
        employeeData.setUserName("mariah_carey");
        employeeData.setPassword("Test222$$$");

        loginPage.enterToTextboxByLabel(driver, "Username", GlobalConstants.ADMIN_ORANGE_USERNAME);
        loginPage.enterToTextboxByLabel(driver, "Password", GlobalConstants.ADMIN_ORANGE_PASSWORD);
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

        addEmployeePage.enterToTextboxByName(driver, "firstName",employeeData.getFirstName());
        addEmployeePage.enterToTextboxByName(driver, "lastName",employeeData.getLastName());
        addEmployeePage.enterToTextboxByLabel(driver, "Employee Id", employeeID);

        addEmployeePage.clickToCreateLoginDetailsCheckbox();
        addEmployeePage.sleepInSecond(2);

        addEmployeePage.enterToUserNameTextbox(employeeData.getUserName());
        addEmployeePage.enterToPasswordTextbox(employeeData.getPassword());
        addEmployeePage.enterToConfirmPasswordTextbox(employeeData.getPassword());


        addEmployeePage.clickToButtonByText(driver, "Save");
        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyTrue(personalDetailPage.isToastMessageDisplayed(driver, "Successfully Saved"));

        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));
        personalDetailPage.sleepInSecond(2);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), employeeData.getFirstName());
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), employeeData.getLastName());
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);

        //Logout
        loginPage = personalDetailPage.clickLogoutOnTopMenu(driver);

        // Login lai bang quyen Employee vua tao ra
        loginPage.enterToTextboxByLabel(driver, "Username", employeeData.getUserName());
        loginPage.enterToTextboxByLabel(driver, "Password", employeeData.getPassword());
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(dashboardPage.isDashboardHeaderDisplayed());
        dashboardPage.sleepInSecond(2);

        verifyTrue(dashboardPage.isModuleByTextInMenuItemDisplayed(driver, "My Info"));

        dashboardPage.clickToModuleByTextInMenuItem(driver, "My Info");

        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), employeeData.getFirstName());
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), employeeData.getLastName());
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);


    }





    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
    private WebDriver driver;
    private LoginPO loginPage;
    private Employee_Data employeeData;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPOPage;
    private PersonalDetailPO personalDetailPage;
    private AddEmployeePO addEmployeePage;

    String employeeID;


}
