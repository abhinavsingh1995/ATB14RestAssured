package org.example;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;

public class basicRest {
    public static void main(String[] args){
        RestAssured
                .given().baseUri("https://jsonplaceholder.typicode.com/").log().all()
                .when().get("todos/2")
                .then().statusCode(200);
    }
}
