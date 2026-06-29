package pageObjects.orangehrm.editNavigation;

import io.qameta.allure.Step;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import pageUIs.orangehrm.editNavigation.PersonalDetailUI;

public class PersonalDetailPO extends EditNavigatorPO {
    private WebDriver driver;
    public PersonalDetailPO(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @Step("Get Firstname textbox attribute value")
    public String getFirstnameTextboxValue() {
        waitElementPresence(driver, PersonalDetailUI.FIRSTNAME_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailUI.FIRSTNAME_TEXTBOX, "value");
    }

    @Step("Get Lastname textbox attribute value")
    public String getLastnameTextboxValue() {
        waitElementPresence(driver, PersonalDetailUI.LASTNAME_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailUI.LASTNAME_TEXTBOX, "value");
    }

    @Step("Get Employee ID textbox attribute value")
    public String getEmployeeTextboxValue() {
        waitElementPresence(driver, PersonalDetailUI.EMPLOYEE_ID_TEXTBOX);
        return getElementDOMProperty(driver, PersonalDetailUI.EMPLOYEE_ID_TEXTBOX, "value");
    }


    public void clickToProfileImage() {
        waitElementClickable(driver, PersonalDetailUI.EDIT_PROFILE_IMAGE);
        clickToElement(driver, PersonalDetailUI.EDIT_PROFILE_IMAGE);

    }

    public String getErrorMessageAtProfileImage() {
        waitElementVisible(driver, PersonalDetailUI.PROFILE_IMAGE_UPLOAD_ERROR_MSG);
        return getElementText(driver, PersonalDetailUI.PROFILE_IMAGE_UPLOAD_ERROR_MSG);
    }

    public Dimension getProfileNaturalImageSize() {
        waitElementVisible(driver, PersonalDetailUI.EDIT_PROFILE_IMAGE);
        int x = Integer.parseInt(getElementDOMProperty(driver, PersonalDetailUI.EDIT_PROFILE_IMAGE, "naturalWidth"));
        int y = Integer.parseInt(getElementDOMProperty(driver, PersonalDetailUI.EDIT_PROFILE_IMAGE, "naturalHeight"));
        return new Dimension(x,y);
    }
}
