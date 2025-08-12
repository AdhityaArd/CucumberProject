package com.Adhitya.cucumber.definitions.Inventory;

import com.Adhitya.pages.InventoryPage;

import com.Adhitya.pages.LoginPage;
import com.Adhitya.utils.DriverUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ProductDisplay{
    LoginPage loginPage;
    InventoryPage inventoryPage;
    private int actual = 0;

    @Given("pengguna masuk halaman login.")
    public void step01(){
        DriverUtil.getDriver().get("https://www.saucedemo.com/v1/index.html");
        loginPage = new LoginPage(DriverUtil.getDriver());
        loginPage.performLogin();
        inventoryPage = new InventoryPage(DriverUtil.getDriver());
    }

    @When("menghitung banyaknya jumlah inventaris barang.")
    public void step02(){

        actual = inventoryPage.getProductSizeInFirstPage();
    }

    @Then("produk harus berjumlah {int} di halaman tersebut.")
    public void step03(int expected){
        Assert.assertEquals(actual,expected);
    }
}
