package com.playLoud.tests;

import com.playLoud.core.TestBase;
import com.playLoud.dto.login.LoginRequestDto;
import com.playLoud.dto.login.LoginResponseDto;
import com.playLoud.dto.users.ErrorDto;
import com.playLoud.dto.users.ErrorListDto;
import com.playLoud.dto.users.UsersRequestDto;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static jdk.internal.vm.vector.VectorSupport.extract;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.containsString;

public class LoginTests extends TestBase {

    LoginRequestDto requestDto = LoginRequestDto.of(EMAIL, PASSWORD);


    @Test
    public void loginSuccessTest() {
        LoginResponseDto loginDto = given()
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post(LOGIN_PATH)
                .then()
                .statusCode(201)
                .extract().response().as(LoginResponseDto.class);

        System.out.println(loginDto.accessToken());
        //eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySWQiOjc0LCJpYXQiOjE3NzE4NTI4NzYsImV4cCI6MTc3MTg1NDA3Nn0.
        // I4yBuezbhddvq6kGGVJkbMl9B8Y7M9tDwVqeY4_6DnY


    }

    @Test
    public void loginWithInvalidPasswordTest() {
        given()
                .contentType(ContentType.JSON)
                .body(UsersRequestDto.of(NAME,
                        EMAIL, "123"))
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat().statusCode(401)
                .assertThat().body("error", equalTo("Unauthorized"));
    }

    @Test
    public void loginWithInvalidEmailTest() {
        ErrorListDto errorListDto = given()
                .contentType(ContentType.JSON)
                .body(UsersRequestDto.of(NAME,
                        "1234gmail.com", PASSWORD))
                .when()
                .post(LOGIN_PATH)
                .then()
                .assertThat().statusCode(400)
                .assertThat().body("message[0]", containsString("email must be an email"))
                .assertThat().body("error", equalTo("Bad Request"))
                //assertThat().body("message", hasItem ("email must be an email")
                .extract().response().as(ErrorListDto.class);
       // System.out.println(errorListDto); //ErrorListDto[message=[email must be an email], error=Bad Request]
    }
}
//{
//  "message": [
//    "email must be an email"
//  ],
//  "error": "Bad Request",
//  "statusCode": 400
//}
