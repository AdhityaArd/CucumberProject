package com.Adhitya.cucumber.definitions.authentications;

import com.Adhitya.pages.InventoryPage;
import com.Adhitya.pages.LoginPage;
import com.Adhitya.utils.DriverUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class PositiveLogin{
    LoginPage loginPage;
    InventoryPage inventoryPage;
    @Given("saat menguji test positive, pengguna masuk ke halaman login.")
    public void step01(){
        DriverUtil.getDriver().get("https://www.saucedemo.com/v1/index.html");
        loginPage = new LoginPage(DriverUtil.getDriver());
        }

    @When("pengguna melakukan login dengan username {string} dan password {string} yang valid.")
    public void step02(String username, String password){
        loginPage.performLogin(username,password);
    }

    @Then("pengguna akan dibawa ke halaman inventory dengan url {string} untuk memeriksa hasil test.")
    public void step03(String url){
        inventoryPage = new InventoryPage(DriverUtil.getDriver());
        Assert.assertEquals(inventoryPage.getCurrentURL(),url);
    }
}
