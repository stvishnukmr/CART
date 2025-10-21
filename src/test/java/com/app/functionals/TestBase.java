package com.app.functionals;

import io.restassured.builder.RequestSpecBuilder;

public class TestBase {
	
	public RequestSpecBuilder requestspecbuilder = new RequestSpecBuilder();
	
	public void handleproxy() {
		String proxyip="";
		String proxyport="";
		
		if(proxyip!=null && proxyport!=null) {
			requestspecbuilder.setProxy(proxyip, Integer.valueOf(proxyport));
		}
	}

}
