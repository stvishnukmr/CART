package com.app.functionals;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;

import java.io.File;
import java.util.Map;

import junit.framework.Assert;

import com.jayway.jsonpath.JsonPath;

import io.cucumber.datatable.DataTable;

public class Stepdefinition {

	@Given("set basrURI {string}")
	public void set_basr_uri(String basrURI) {
		RestAssured.baseURI = basrURI;
	}

	@Given("set basepath {string}")
	public void set_basepath(String basepath) {
		RestAssured.basePath = basepath;
	}

	@When("set headers")
	public void set_headers(DataTable dataTable) {
		Map<String, String> asMap = dataTable.asMap();
		asMap.forEach((key, value) -> Globalproperties.addglobalheaders(key, value));
	}

	@When("set inputpayload {string}")
	public void set_inputpayload(String fileload) {
		File fileinput = new File(fileload);
		Globalproperties.setInputpayload(fileinput);
	}

	@When("click postsend")
	public void click_postsend() {
		new Implementation().posttest();
	}

	@When("click getsend")
	public void click_getsend() {
		new Implementation().gettest();
	}

	@When("click puttsend")
	public void click_puttsend() {
		new Implementation().puttest();
	}

	@Then("validate the statuscode {int}")
	public void validate_the_statuscode(Integer int1) {
		Globalproperties.getResponse().getStatusCode();
	}

	@Then("validate the response {string}")
	public void validate_the_response(String string) {
		String asString = Globalproperties.getResponse().body().asString();
		asString.contains(asString);
	}

	@Then("validate the ID {string} as {string}")
	public void validate_the_id_as(String string, String string2) {
		String asString = Globalproperties.getResponse().body().asString();
		String string3 = JsonPath.parse(asString).read(string2).toString();
		Assert.assertEquals(string3, string);
		
	}
	@Then("validate the response matches {string} as {string}")
	public void validate_the_response_matches_as(String value, String attr) {
	   String asString = Globalproperties.getResponse().body().asString();
	   String actualvalue = JsonPath.parse(asString).read(attr).toString();
	   Assert.assertEquals(actualvalue, value);
	}

	@Then("clickrest")
	public void clickrest() {
		Globalproperties.reset();
	}
}
