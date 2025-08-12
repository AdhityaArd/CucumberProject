package com.Adhitya.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By productslocator = By.xpath("//div[@class='inventory_item']");
    private By productSortLocator = By.xpath("//select[@class='product_sort_container']");
    private By productNamesLocator = By.xpath("//div[@class='inventory_item_name']");

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public String getCurrentURL(){
        return driver.getCurrentUrl();
    }

    public int getProductSizeInFirstPage(){
        return driver.findElements(productslocator).size();
    }

    public List<String> SortingBy(String value){
        Select select = new Select(driver.findElement(productSortLocator));
        select.selectByValue(value);

        List<String> actuals = new ArrayList<String>();

        return actuals;
    }

    public List<String> getExpectedTitles(List<String>actuals){

        List<WebElement> items = driver.findElements(productNamesLocator);
        for (WebElement item : items){
            actuals.add(item.getText());
        }

        List<String> expected = new ArrayList<String>(actuals);
        Collections.sort(expected);

        return expected;
    }
}
