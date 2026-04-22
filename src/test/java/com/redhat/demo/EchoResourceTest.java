package com.redhat.demo;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class EchoResourceTest {

    @Test
    void testEchoWithMessage() {
        given()
                .queryParam("message", "hello")
                .when().get("/echo")
                .then()
                .statusCode(200)
                .body(is("hello"));
    }

    @Test
    void testEchoWithoutMessage() {
        given()
                .when().get("/echo")
                .then()
                .statusCode(200)
                .body(is("Usage: GET /echo?message=your+text+here"));
    }
}
