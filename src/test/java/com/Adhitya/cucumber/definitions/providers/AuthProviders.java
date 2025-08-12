package com.Adhitya.cucumber.definitions.providers;

import com.Adhitya.pages.LoginPage;
import com.Adhitya.utils.DriverManager;
import org.openqa.selenium.WebDriver;

public class AuthProviders {
    protected DriverManager driverManager;
    protected WebDriver driver;
    protected LoginPage loginPage;

    public AuthProviders initialize(){
        driverManager = new DriverManager();
        driver = driverManager.getDriver();
        loginPage = new LoginPage(driver);
        return this;
    }

    public void open(String url){
        driver.get(url);
    }

    public void open(){
        open("https://www.saucedemo.com/v1/index.html");
    }

    public void close(){
        driverManager.quitDriver();
    }
}
