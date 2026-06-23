package clients;

import core.ApiRoutes;
import core.AuthType;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class AuthClient extends BaseClient {
    public AuthClient(){
        this.BASE_URI = String.format("%s/auth",ApiRoutes.IDENTITY_SERVICE);
    }

    public Response signUpWithoutAllure(String email, boolean testFlag) {
        return jsonRequest()
                .body(buildBody("verify_key", email, "test_flag", testFlag))
                .when()
                .post("/sign-up");
    }

    public Response signUp(String email, boolean testFlag) {
        return allureJsonRequest()
                .body(buildBody("verify_key", email, "test_flag", testFlag))
                .when()
                .post("/sign-up");
    }

    public Response verifyOtpWithoutAllure(String email, String otp) {
        return jsonRequest()
                .body(buildBody("verify_key", email,"verify_code", otp))
                .when()
                .post("/verify-otp");
    }

    public Response verifyOtp(String email, String otp) {
        return allureJsonRequest()
                .body(buildBody("verify_key", email,"verify_code", otp))
                .when()
                .post("/verify-otp");
    }

    public Response updatePasswordSignUpWithoutAllure(String token, String password) {
        return jsonRequest()
                .body(buildBody("token", token, "password", password))
                .when()
                .post("/update-password-sign-up");
    }

    public Response updatePasswordSignUp(String token, String password) {
        return allureJsonRequest()
                .body(buildBody("token", token, "password", password))
                .when()
                .post("/update-password-sign-up");
    }

    public Response signInWithoutAllure(String email, String password) {
        return jsonRequest()
                .body(buildBody("user_email", email, "user_password", password))
                .when()
                .post("/sign-in");
    }

    public Response signIn(String email, String password) {
        return allureJsonRequest()
                .body(buildBody("user_email", email, "user_password", password))
                .when()
                .post("/sign-in");
    }

    public Response resetPasswordWithoutAllure(String email, boolean testFlag){
        return jsonRequest()
                .body(buildBody("user_email", email, "test_flag", testFlag))
                .when()
                .post("/reset-password");
    }

    public Response resetPassword(String email, boolean testFlag){
        return allureJsonRequest()
                .body(buildBody("user_email", email, "test_flag", testFlag))
                .when()
                .post("/reset-password");
    }

    public Response updatePasswordReset(String token, String password){
        return allureJsonRequest()
                .body(buildBody("token", token, "password", password))
                .when()
                .post("/update-password-reset");
    }

    public Response updatePassword(AuthType authType, String oldPassword, String newPassword){
        return allureJsonRequest(authType)
                .body(buildBody("old_password", oldPassword, "new_password", newPassword))
                .when()
                .post("/update-password");
    }

    public Response refreshToken(String refreshToken) {
        return allureJsonRequest()
                .body(buildBody("refresh_token", refreshToken))
                .when()
                .post("/refresh-token");
    }

    public Response logoutWithoutAllure(AuthType authType) {
        return addRefreshTokenHeader(jsonRequest(authType))
                .when()
                .post("/logout");
    }

    public Response logout(AuthType authType) {
        return addRefreshTokenHeader(allureJsonRequest(authType))
                .when()
                .post("/logout");
    }

    public Response validateToken(String accessToken, String clientId){
        return given()
                .filter(new AllureRestAssured())
                .baseUri(BASE_URI)
                .param("client_id", clientId)
                .param("token", accessToken)
                .when()
                .get("/validate");
    }

    public Response getRole(AuthType authType){
        return allureJsonRequest(authType)
                .when()
                .get("/role");
    }
}
