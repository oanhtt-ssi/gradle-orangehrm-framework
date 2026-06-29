package employee;

import core.BasePage;
import core.BaseTest;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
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

public class Level_22_LiveCode extends BaseTest {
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
        employeeFirstName = "Mike";
        employeeLastName = "Tomlin";
        employeeUsername = "mike" + getRandomNumber();
        employeePassword = "Oanh222$$$";

        loginPage.enterToTextboxByLabel(driver, "Username", adminUsername);
        loginPage.enterToTextboxByLabel(driver, "Password", adminPassword);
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

        addEmployeePage.enterToTextboxByName(driver, "firstName",employeeFirstName);
        addEmployeePage.enterToTextboxByName(driver, "lastName",employeeLastName);
        employeeID = addEmployeePage.getEmployeeIDValue();
        addEmployeePage.sleepInSecond(2);

        employeeID = addEmployeePage.getTextboxValueByLabel(driver, "Employee Id");

        addEmployeePage.getTextboxValueByName(driver, "firstName");
        addEmployeePage.getTextboxValueByName(driver, "lastName");
        addEmployeePage.getTextboxValueByLabel(driver, "Employee Id");

        addEmployeePage.clickToCreateLoginDetailsCheckbox();
        addEmployeePage.sleepInSecond(2);

        addEmployeePage.enterToUserNameTextbox(employeeUsername);
        addEmployeePage.enterToPasswordTextbox(employeePassword);
        addEmployeePage.enterToConfirmPasswordTextbox(employeePassword);


        addEmployeePage.clickToButtonByText(driver, "Save");
        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyTrue(personalDetailPage.isToastMessageDisplayed(driver, "Successfully Saved"));

        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));
        personalDetailPage.sleepInSecond(2);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), employeeFirstName);
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), employeeLastName);
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);

        //Logout
        loginPage = personalDetailPage.clickLogoutOnTopMenu(driver);

        // Login lai bang quyen Employee vua tao ra
        loginPage.enterToTextboxByLabel(driver, "Username", employeeUsername);
        loginPage.enterToTextboxByLabel(driver, "Password", employeePassword);
        loginPage.clickToButtonByText(driver, "Login");
        dashboardPage = PageGenerator.getPage(DashboardPO.class, driver);

        verifyTrue(dashboardPage.isLoadingSpinnerDisappear(driver));
        verifyTrue(dashboardPage.isDashboardHeaderDisplayed());
        dashboardPage.sleepInSecond(2);

        verifyTrue(dashboardPage.isModuleByTextInMenuItemDisplayed(driver, "My Info"));

        dashboardPage.clickToModuleByTextInMenuItem(driver, "My Info");

        personalDetailPage = PageGenerator.getPage(PersonalDetailPO.class, driver);

        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "firstName"), employeeFirstName);
        verifyEquals(personalDetailPage.getTextboxValueByName(driver, "lastName"), employeeLastName);
        verifyEquals(personalDetailPage.getTextboxValueByLabel(driver, "Employee Id"), employeeID);


    }

    @Test
    public void Employee_02_UploadAvatar(){
        personalDetailPage.clickToProfileImage();
        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));

        Dimension oldProfileImageSize = personalDetailPage.getProfileNaturalImageSize();
        //Invalid File type
        personalDetailPage.uploadMultipleFiles(driver,"file.pdf");
        verifyEquals(personalDetailPage.getErrorMessageAtProfileImage(), "File type not Allow");

        personalDetailPage.uploadMultipleFiles(driver,"text.txt");
        verifyEquals(personalDetailPage.getErrorMessageAtProfileImage(), "File type not Allow");


        //Maximum Size
        personalDetailPage.uploadMultipleFiles(driver,"1.67MB.jpg");
        verifyEquals(personalDetailPage.getErrorMessageAtProfileImage(), "Attachment Size Exceeded");

        personalDetailPage.uploadMultipleFiles(driver,"3.4MB.jpg");
        verifyEquals(personalDetailPage.getErrorMessageAtProfileImage(), "Attachment Size Exceeded");
        //Maximum Dimension

        personalDetailPage.uploadMultipleFiles(driver,"dimension.jpg");

        //Valid type
        personalDetailPage.uploadMultipleFiles(driver,"Tree.png");

        personalDetailPage.uploadMultipleFiles(driver,"giphy.gif");

        personalDetailPage.clickToButtonByText(driver, "Save");

        verifyTrue(personalDetailPage.isToastMessageDisplayed(driver, "Successfully Updated"));

        verifyTrue(personalDetailPage.isLoadingSpinnerDisappear(driver));
        personalDetailPage.sleepInSecond(2);

        Dimension newProfileImageSize = personalDetailPage.getProfileNaturalImageSize();

        verifyNotEquals(oldProfileImageSize, newProfileImageSize);

    }

    @Test
    public void Employee_03_EditPersonalDetails(){


    }

    @Test
    public void Employee_04_ContactDetails(){

    }

    @Test
    public void Employee_05_EmergencylDetails(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_06_Dependents(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_07_Jobs(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_08_Salary(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_09_Tax(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_10_Qualification(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }

    @Test
    public void Employee_11_Search(){
        //Edit Employee vs quyen Admin
        //View Employee vs quyen Employee
        //Edit Employee vs quyen Employee
        //View Employee vs quyen Admin

    }


    @AfterClass(alwaysRun = true)
    public void afterClass(){
        closeBrowser();
    }

}
