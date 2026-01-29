package com.qa.bdd.Post;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class NormalPostCall {
	
	@Given("Validate Normal Post call with Assertions")
	public void normalPostcall() {
		JSONObject jsonobj = new JSONObject();
		jsonobj.put("title", "foo");
		jsonobj.put("body", "bar");
		jsonobj.put("userId", 1);
		
		Response response =  RestAssured.given().header("Content-Type","application/json").
				body(jsonobj.toString()).post("https://jsonplaceholder.typicode.com/posts");
		
		int statuscode = response.statusCode();
		System.out.println("Actual status code -----> = "+statuscode);
		Assert.assertEquals(statuscode, 201);
		
		String statusline = response.statusLine();
		System.out.println("Actual status Line -----> = "+statusline);
		Assert.assertEquals(statusline, "HTTP/1.1 201 Created");
		
		ResponseBody responsebody = response.body();
		System.out.println("<---------Actual Response Body -----> ");
		System.out.println(responsebody.asString());
		
		String str = responsebody.jsonPath().getString("body");
		System.out.println("body ----> = " +str );
		
		//Assert with linenumber17 and responsebody
		String exp = jsonobj.getString("body");
		System.out.println("exp ----> = " +exp );
		Assert.assertEquals(exp, str);
	}

}
