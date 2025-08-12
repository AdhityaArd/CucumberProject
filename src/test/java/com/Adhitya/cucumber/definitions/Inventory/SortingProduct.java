package com.Adhitya.cucumber.definitions.Inventory;

import com.Adhitya.pages.InventoryPage;
import com.Adhitya.pages.LoginPage;
import com.Adhitya.utils.DriverUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class SortingProduct{
    InventoryPage inventoryPage;
    LoginPage loginPage;
    private List<String> actuals;


    @Given("di produk display scenario, pengguna wajib melakukan login.")
    public void step01(){
        DriverUtil.getDriver().get("https://www.saucedemo.com/v1/index.html");
        loginPage = new LoginPage(DriverUtil.getDriver());
        loginPage.performLogin();
        inventoryPage = new InventoryPage(DriverUtil.getDriver());
    }

    @When("mensorting produk berdasarkan {string}.")
    public void step02(String sorting){
        actuals = inventoryPage.SortingBy(sorting);
    }

    @Then("produk harus sudah diurutkan berdasarkan jenis sorting.")
    public void step03(){
        Assert.assertEquals(actuals, inventoryPage.getExpectedTitles(actuals));
    }
}
