package com.qa.bdd.Post;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.junit.Assert;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.Given;

public class CompareTwoJsonFile {
	
	@Given("Validate Post call with compare two json files")
	public void comparetwojsonfilecheck() throws IOException {
		
		System.out.println("Validate Post call with compare two json files");
		String aFile = Files.readString(Paths.get("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework\\src\\test\\resources\\body1.json"));
        String bFile = Files.readString(Paths.get("C:\\Users\\vijay\\Documents\\eclipse\\RestAssuredBDDFramework\\src\\test\\resources\\body2.json"));
	    
        ObjectMapper mapper = new ObjectMapper();
        JsonNode Ffile = mapper.readTree(aFile);
        JsonNode Sfile = mapper.readTree(bFile);
        
        Assert.assertTrue(Ffile.equals(Sfile));
	
	}

}
