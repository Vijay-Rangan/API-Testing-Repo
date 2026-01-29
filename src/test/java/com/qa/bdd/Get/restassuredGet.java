package com.qa.bdd.Get;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;


public class restassuredGet {
	
	
	@Given("Validate Get call with Assertions")
	public void Getcallcheck(){
		//Get call with some assertions
		Response response = RestAssured.get("https://jsonplaceholder.typicode.com/users/1");
		int statuscode = response.statusCode();
		System.out.println("Actual status code -----> = "+statuscode);
		Assert.assertEquals(statuscode, 200);
		
		String statusline = response.statusLine();
		System.out.println("Actual status Line -----> = "+statusline);
		Assert.assertEquals(statusline, "HTTP/1.1 200 OK");
		
		ResponseBody responsebody = response.body();
		System.out.println("<---------Actual Response Body -----> ");
		System.out.println(responsebody.prettyPrint());
		
		String str = responsebody.jsonPath().getString("address.street");
		System.out.println("Adress ----> = " +str );

		}
	}	
	
