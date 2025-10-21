package com.app.functionals;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GenerateAuthToken extends TestBase{
	
	public String generateauth() {
		String res;
		Response response = RestAssured.given(requestspecbuilder.build())
		.baseUri("https://fakestoreapi.com")
		.formParam("creadential user", "afkdhaasf")
		.formParam("creadential pass", "dkfhkdhf")
		.formParam("granttype", "jahsjkd")
		.formParam("scope", "kjafa")
		.contentType(ContentType.URLENC)
		.accept(ContentType.JSON).post();
		return res = response.jsonPath().getString("access_token");
		
	}
	

}
