package com.qa.bdd.Post;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ModifyExistingJsonInject {
	
	@Given("Validate Post call with Modify and inject")
	public void ModifyExistingJsonInjectcheck() throws FileNotFoundException, IOException {
		
		ObjectMapper mapper = new ObjectMapper();

        // Step 1: Read JSON file into a tree
        File file = new File("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework"
        		+ "\\src\\test\\resources\\body1.json");
        ObjectNode node = (ObjectNode) mapper.readTree(file);

        // Step 2: Modify values
        node.put("title", "Ajith");
     
        // Step 3: Write changes back to the file
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, node);

        // Step 4: Inject modified file into RestAssured POST call
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(file)   // directly pass the modified file
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println("<--------- Actual Response Body ----->");
        System.out.println(response.getBody().asString());
        
        //Getting the value from modified json file
        System.out.println(node.get("title").asText());

        
    }
	}


