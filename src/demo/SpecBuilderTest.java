package demo;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.location;

public class SpecBuilderTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		AddPlace a = new AddPlace();
		location l = new location();
		a.setAccuracy(50);
		a.setAddress("noida");
		a.setLanguage("english");
		a.setName("Shikhar");
		a.setPhone_number("(+91) 8299225080");
		a.setWebsite("https://rahulshettyacademy.com");
		List<String> myList = new ArrayList<String>();
		myList.add("abc");
		myList.add("hgf");
		a.setTypes(myList);
		l.setLat(-38.95836);
		l.setLng(33.2548);
		a.setLocation(l);
		
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("Key", "qaClick123").setContentType(ContentType.JSON).build();
		ResponseSpecification resSpec = new ResponseSpecBuilder().expectStatusCode(200).build();
		Response res = given().spec(req).body(a)
				.when().post("/maps/api/place/add/json")
				.then().log().all().spec(resSpec).extract().response();
		
		
		

	}

}
