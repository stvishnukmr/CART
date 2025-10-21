package com.app.functionals;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Vishnu\\eclipse-workspace\\API_Cucumber_Cart\\src\\test\\java\\com\\app\\functionals\\cart.feature"
,glue = "com.app.functionals"
,dryRun = false
,publish = true
,monochrome = true
,plugin = {
				"html:target/reports/reports.html",
				"json:target/reports/reports-j.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
				
)
public class Runner {

}
