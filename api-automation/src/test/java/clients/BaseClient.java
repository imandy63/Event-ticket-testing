package clients;

import core.AuthType;
import core.TokenManager;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import models.auth.TokenPair;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BaseClient {

    protected String BASE_URI;

    private RequestSpecification applyAuth(RequestSpecification request, AuthType authType) {
        if (authType == AuthType.AUTH){
            request
                    .header("Authorization", "Bearer " + TokenManager.getAccessToken());
        } else if (authType == AuthType.AUTH_NON_BEARER) {
            request.header("Authorization", TokenManager.getAccessToken());
        } else if (authType == AuthType.INVALID) {
            request.header("Authorization", "Bearer invalid_token");
        } else if (authType == AuthType.MALFORMED){
            request.header("Authorization", "Bearer");
        }
        return request;
    }

    protected RequestSpecification jsonRequest(AuthType authType) {
        RequestSpecification base = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON);
        return applyAuth(base, authType);
    }

    protected RequestSpecification jsonRequest(TokenPair tokenPair){
        RequestSpecification request = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON);
        if(tokenPair != null){
            request.header(
                    "Authorization",
                    "Bearer " + tokenPair.getAccessToken()
            );
        }

        return request;
    }

    protected RequestSpecification allureJsonRequest(AuthType authType) {
        return applyAuth(given()
                .filter(new AllureRestAssured())
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON), authType);
    }

    protected RequestSpecification allureJsonRequest(TokenPair tokenPair) {
        RequestSpecification request = given()
                .baseUri(BASE_URI)
                .filter(new AllureRestAssured())
                .contentType(ContentType.JSON);
        if(tokenPair != null){
            request.header(
                    "Authorization",
                    "Bearer " + tokenPair.getAccessToken()
            );
        }

        return request;
    }

    protected RequestSpecification allureJsonRequest() {
        return allureJsonRequest(AuthType.NO_AUTH);
    }

    protected RequestSpecification jsonRequest() {
        return jsonRequest(AuthType.NO_AUTH);
    }

    protected RequestSpecification allureFormRequest(AuthType authType){
        RequestSpecification base = given()
                .filter(new AllureRestAssured())
                .baseUri(BASE_URI)
                .contentType(ContentType.MULTIPART);

        return applyAuth(base, authType);
    }

    protected RequestSpecification formRequest(AuthType authType){
        RequestSpecification base = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.MULTIPART);

        return applyAuth(base, authType);
    }

    protected RequestSpecification addRefreshTokenHeader(RequestSpecification request){
        return request.header("rtoken-id", TokenManager.getRefreshToken());
    }

    protected Map<String, Object> buildBody(Object... keyValues) {
        Map<String, Object> map = new HashMap<>();

        for (int i = 0; i < keyValues.length; i += 2) {
            String key = (String) keyValues[i];
            Object value = keyValues[i + 1];

            if (value != null) {
                map.put(key, value);
            }
        }

        return map;
    }

    protected RequestSpecification addParams(RequestSpecification request, String firstParameterName, Object firstParameterValue, Object ...parameterNameValuePairs){
        if(firstParameterValue != null){
            request.param(firstParameterName, firstParameterValue);
        }
        for (int i = 0; i < parameterNameValuePairs.length; i+=2){
            if(parameterNameValuePairs[i] != null && parameterNameValuePairs[i+1] != null){
                request.param(parameterNameValuePairs[i].toString(), parameterNameValuePairs[i+1]);
            }
        }
        return request;
    }
}
