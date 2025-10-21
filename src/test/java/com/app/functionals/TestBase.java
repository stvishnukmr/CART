package com.app.functionals;

import io.restassured.builder.RequestSpecBuilder;

public class TestBase {
	
	public RequestSpecBuilder requestspecbuilder = new RequestSpecBuilder();
	
	//changes for git
	//ch
	//check
	
	public TestBase() {
		handleproxy();
	}
	
	public void handleproxy() {
		String proxyip="";
		String proxyport="";
		
		if(proxyip!=null && proxyport!=null) {
			requestspecbuilder.setProxy(proxyip, Integer.valueOf(proxyport));
		}
	}

}
