package com.qa.bdd.Post;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class OneFileInjectPostCall {
	
	
	@Given("Validate Post call with one file injection")
	public void fileinjectwithoutreading() {

		System.out.println("========Validate Post call with one file injection=========");
		//Inject the file directly without reading
		File jsonFile = new File("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework\\src\\test\\resources\\body1.json");
	    
	    Response response = RestAssured.given()
	            .header("Content-Type", "application/json")
	            .body(jsonFile)   // <-- Directly pass File object
	            .post("https://jsonplaceholder.typicode.com/posts");
	    
	    ResponseBody responseBody = response.body();
	    System.out.println("<---------Actual Response Body -----> ");
	    System.out.println(responseBody.asString());

	}
	
	@When("validate Post call with Read")
	public void OneFileInjectPostCallcheck() throws IOException {
		
		//Read json file and inject and validate
		System.out.println("========validate Post call with Read=========");
		
		String str = new String(Files.readAllBytes(Paths.get("C:\\Users\\vijay\\Documents\\eclipse\\"
				+ "RestAssuredBDDFramework\\src\\test\\resources\\body1.json")));
	    
		Response response =  RestAssured.given().header("Content-Type","application/json").
				body(str).post("https://jsonplaceholder.typicode.com/posts");
		
		ResponseBody responsebody = response.body();
		System.out.println("<---------Actual Response Body -----> ");
		System.out.println(responsebody.asString());
	}

}
