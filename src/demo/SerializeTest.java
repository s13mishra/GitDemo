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

public class SerializeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// set base URI so RestAssured knows which host to call
		RestAssured.baseURI = "https://rahulshettyacademy.com";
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
		
		Response res1 = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(a)
				.when().post("/maps/api/place/add/json")
				.then().log().all().assertThat().statusCode(200).extract().response();
		
		

	}

}
