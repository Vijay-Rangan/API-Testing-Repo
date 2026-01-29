package com.qa.bdd.Post;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TwoJsonFilesHandling {
	
	@Given("Validate Post call with Two json files Handling")
	public void TwoJsonfilesHandleing() throws IOException {
		ObjectMapper mapper = new ObjectMapper();

        // Step 1: Read value from JSON file A
        File fileA = new File("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework\\src\\test\\resources\\body1.json");
        JsonNode nodeA = mapper.readTree(fileA);
        String nameValue = nodeA.get("title").asText();   // read "name" field

        System.out.println("Value read from file A: " + nameValue);

        // Step 2: Load JSON file B and modify it with value from A
        File fileB = new File("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework\\src\\test\\resources\\body2.json");
        ObjectNode nodeB = (ObjectNode) mapper.readTree(fileB);

        // Modify field in file B
        nodeB.put("title", nameValue);   // inject "name" from A into "title" of B

        // Optionally overwrite file B with updated content
        mapper.writerWithDefaultPrettyPrinter().writeValue(fileB, nodeB);

        // Step 3: Inject modified JSON B into POST call
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(nodeB.toString())   // send modified JSON as body
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println("<--------- Actual Response Body ----->");
        System.out.println(response.getBody().asString());
        String titleBfile= nodeB.get("title").asText();
        System.out.println("B file title --- > "+titleBfile);
        
        String titleresponse = response.jsonPath().getString("title");
        System.out.println("Response title --- > "+titleresponse);

	}

}
