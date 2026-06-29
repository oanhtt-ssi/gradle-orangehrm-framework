package pageObjects.saucelab;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pageUIs.saucelab.ProductPageUI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductPO extends BasePage {
    private WebDriver driver;

    public ProductPO(WebDriver driver) {
        this.driver = driver;
    }

    public void sortBy(String sortCriteria) {
        waitElementClickable(driver, ProductPageUI.SORT_DROPDOWN);
        selectItemInDropdown(driver, ProductPageUI.SORT_DROPDOWN, sortCriteria);

    }

    public String getSortItemSelected(){
        waitElementVisible(driver, ProductPageUI.SORT_DROPDOWN);
        return getSelectedItemInDropdown(driver, ProductPageUI.SORT_DROPDOWN);
    }

    public boolean isProductNameSortByAscending() {
        List<WebElement> productName = getListElement(driver, ProductPageUI.PRODUCT_NAME_TEXT);

        ArrayList<String> productList = new ArrayList<String>();

        for (WebElement product : productName){
            productList.add(product.getText());
        }

        ArrayList<String> sortedList = new ArrayList<String>();

        for (String product : productList){
            sortedList.add(product);
        }

        Collections.sort(sortedList);

        return productList.equals(sortedList);

    }

    public boolean isProductNameSortByDescending() {
        List<WebElement> productName = getListElement(driver, ProductPageUI.PRODUCT_NAME_TEXT);

        ArrayList<String> productList = new ArrayList<String>();

        for (WebElement product : productName){
            productList.add(product.getText());
        }

        ArrayList<String> sortedList = new ArrayList<String>();

        for (String product : productList){
            sortedList.add(product);
        }

        Collections.sort(sortedList);
        Collections.reverse(sortedList);

        return productList.equals(sortedList);

    }

    public boolean isProductPriceSortByAscending() {
        List<WebElement> productPrice = getListElement(driver, ProductPageUI.PRODUCT_PRICE_TEXT);

        ArrayList<Float> productList = new ArrayList<Float>();

        for (WebElement product : productPrice){
            String productPriceValue = product.getText();
            productPriceValue = productPriceValue.replace("$", "");
            productList.add(Float.parseFloat(product.getText().replace("$", "")));
        }

        ArrayList<Float> sortedList = new ArrayList<Float>();

        for (Float product : productList){
            sortedList.add(product);
        }

        Collections.sort(sortedList);

        return productList.equals(sortedList);
    }

    public boolean isProductNamPriceSortByDescending() {
        List<WebElement> productPrice = getListElement(driver, ProductPageUI.PRODUCT_PRICE_TEXT);

        ArrayList<Float> productList = new ArrayList<Float>();

        for (WebElement product : productPrice){
            String productPriceValue = product.getText();
            productPriceValue = productPriceValue.replace("$", "");
            productList.add(Float.parseFloat(product.getText().replace("$", "")));
        }

        ArrayList<Float> sortedList = new ArrayList<Float>();

        for (Float product : productList){
            sortedList.add(product);
        }

        Collections.sort(sortedList);
        Collections.reverse(sortedList);

        return productList.equals(sortedList);
    }
}
