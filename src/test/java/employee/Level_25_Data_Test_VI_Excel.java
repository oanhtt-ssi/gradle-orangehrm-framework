package employee;

import core.BaseTest;
import core.GlobalConstants;
import model.Employee;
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
import utilities.ExcelConfig;

public class Level_25_Data_Test_VI_Excel extends BaseTest {


    @Parameters({"Browser","Url"})
    @BeforeClass
    public void beforeClass(String browserName, String url){
        driver = getBrowserDriver(browserName, url);
        loginPage = PageGenerator.getPage(LoginPO.class, driver);
        employeeData = Employee.getEmployee();
        excelConfig = ExcelConfig.getExcelData();
        excelConfig.switchToSheet("Employee");

        adminUsername = "oanhtt";
        adminPassword = "Oanh222$$$";
        employeeID = String.valueOf(getRandomNumber());

        employeeUsername = excelConfig.getCellData("UserName", 2) + getRandomNumber();
        employeeEmail = excelConfig.getCellData("EmailAddress", 2) + getRandomNumber() + "@gmail.com";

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

        addEmployeePage.enterToTextboxByName(driver, "firstName",excelConfig.getCellData("FirstName", 2));
        addEmployeePage.enterToTextboxByName(driver, "lastName",excelConfig.getCellData("LastName", 2));
        addEmployeePage.enterToTextboxByLabel(driver, "Employee Id", employeeID);

        addEmployeePage.clickToCreateLoginDetailsCheckbox();
        addEmployeePage.sleepInSecond(2);

        addEmployeePage.enterToUserNameTextbox(excelConfig.getCellData("UserName", 2));
        addEmployeePage.enterToPasswordTextbox(excelConfig.getCellData("Password", 2));
        addEmployeePage.enterToConfirmPasswordTextbox(excelConfig.getCellData("Password", 2));


        addEmployeePage.clickToButtonByText(driver, "Save");
        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyTrue(personalDetailPage.isToastMessageDisplayed(driver, "Successfully Saved"));

        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));
        personalDetailPage.sleepInSecond(2);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), excelConfig.getCellData("FirstName",2 ));
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), excelConfig.getCellData("LastName", 2));
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);

        //Logout
        loginPage = personalDetailPage.clickLogoutOnTopMenu(driver);

        // Login lai bang quyen Employee vua tao ra
        loginPage.enterToTextboxByLabel(driver, "Username", excelConfig.getCellData("UserName", 2));
        loginPage.enterToTextboxByLabel(driver, "Password", excelConfig.getCellData("Password", 2));
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(dashboardPage.isDashboardHeaderDisplayed());
        dashboardPage.sleepInSecond(2);

        verifyTrue(dashboardPage.isModuleByTextInMenuItemDisplayed(driver, "My Info"));

        dashboardPage.clickToModuleByTextInMenuItem(driver, "My Info");

        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), excelConfig.getCellData("FirstName", 2));
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), excelConfig.getCellData("LastName", 2));
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);


    }





    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }
    private WebDriver driver;
    private LoginPO loginPage;
    private Employee employeeData;
    private DashboardPO dashboardPage;
    private EmployeeListPO employeeListPOPage;
    private PersonalDetailPO personalDetailPage;
    private AddEmployeePO addEmployeePage;
    private ExcelConfig excelConfig;

    String employeeID, adminUsername, adminPassword, employeeUsername, employeePassword, employeeEmail;


}
