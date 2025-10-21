package com.app.functionals;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;

public class Globalproperties {
	
	private static Map<String, String> globalheaders = new HashMap<String, String>();
	private static Response globalresponse=null;
	private static File inputpayload=null;
	public static Map<String, String> getGlobalheaders() {
		return globalheaders;
	}
	public static void setGlobalheaders(Map<String, String> globalheaders) {
		Globalproperties.globalheaders = globalheaders;
	}
	public static Response getResponse() {
		return globalresponse;
	}
	public static void setResponse(Response response) {
		Globalproperties.globalresponse = response;
	}
	public static File getInputpayload() {
		return inputpayload;
	}
	public static void setInputpayload(File inputpayload) {
		Globalproperties.inputpayload = inputpayload;
	}
	
	public static void addglobalheaders(String key, String value) {
		globalheaders.put(key, value);
	}
	
	public static void reset() {
		globalheaders = new HashMap<String, String>();
		globalresponse=null;
		inputpayload=null;
	}

}
