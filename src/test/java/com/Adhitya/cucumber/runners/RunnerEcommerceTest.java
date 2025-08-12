package com.Adhitya.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {
        "src/test/resources/features/Authentication.feature",
        "src/test/resources/features/Inventory.feature",
}, glue = {
        "com.Adhitya.cucumber.definitions.authentications",
        "com.Adhitya.cucumber.definitions.Inventory",
}, plugin = {
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",})
public class RunnerEcommerceTest extends AbstractTestNGCucumberTests{
}
