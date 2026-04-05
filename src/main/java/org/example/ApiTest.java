package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ApiTest {
    @Test
    public void test1() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";
        RestAssured.useRelaxedHTTPSValidation();

        Response response = RestAssured
                .given()
                .header("accept", "application/json")
                .when()
                .get("/BookStore/v1/Books")
                .then()
                //.log().all()
                .extract().response();
        int statusCode = response.getStatusCode();
        String author = response.jsonPath().getString("books[0].author");
        String publisher = response.jsonPath().getString("books[0].publisher");
        Assert.assertEquals(statusCode, 200);
        Assert.assertEquals(author, "Richard E. Silverman");
        Assert.assertEquals(publisher, "O'Reilly Media");



    }
    @Test
    public void test2() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";
        RestAssured.useRelaxedHTTPSValidation();
        JSONObject requestBody = new JSONObject();
        String name = "RichardE.Silverman" + System.currentTimeMillis();;
        String password = "Luksona90#@";

        requestBody.put("userName", name);
        requestBody.put("password", password);

        Response response = RestAssured
                .given()
                .header("accept", "application/json")
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post("Account/v1/User")
                .then()
                //.log().all()
                .extract().response();
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 201);
        Assert.assertNotNull(response.jsonPath().getString("userID"));
        System.out.println(response.jsonPath().getString("userID"));



    }
    @Test
    public void test3() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com";
        RestAssured.useRelaxedHTTPSValidation();

        JSONObject requestBody = new JSONObject();
        String name = "RichardESilverman" + System.currentTimeMillis();;
        String password = "1234";
        requestBody.put("userName", name);
        requestBody.put("password", password);

        Response response = RestAssured
                .given()
                .header("accept", "application/json")
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post("Account/v1/User")
                .then()
                .log().all()
                .extract().response();
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 400);
        String error = "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.";
        Assert.assertEquals(response.jsonPath().getString( "message"), error);




    }
}
