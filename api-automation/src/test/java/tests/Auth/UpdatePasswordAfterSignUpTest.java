package tests.Auth;

import clients.AuthClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import steps.AuthSteps;
import utils.AllureAttachment;
import utils.JsonUtils;
import utils.StringVariation;
import utils.TestDataGenerator;

import java.util.Map;

@Epic("AUTH")
@Feature("Update password after signup")
public class UpdatePasswordAfterSignUpTest extends AuthBaseTest {

    AuthSteps authSteps = new AuthSteps();
    AuthClient authClient = new AuthClient();

    private String email;
    private String token;

    @BeforeEach
    public void Setup(){
        email = TestDataGenerator.RandomEmail();

        authClient.signUpWithoutAllure(email, true)
                .then()
                .statusCode(200);

        Response response = authClient.verifyOtpWithoutAllure(email,testOtp);

        response.then().statusCode(200);

        token = response.jsonPath().getString("data.token");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_01 - Valid should return 200")
    public void update_password_after_signup_valid_should_return_200(){

        authSteps.setPasswordAfterSignup(token, validPassword)
                .then()
                .statusCode(200);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_02 - Invalid token should return 401")
    public void update_password_after_signup_with_invalid_token_should_return_401(){
        authSteps.setPasswordAfterSignup("invalid_token", validPassword)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_03 - Empty and missing token should return 400")
    @NullAndEmptySource
    public void update_password_after_signup_with_empty_and_missing_token_should_return_400(String invalidToken){
        authSteps.setPasswordAfterSignup(invalidToken, validPassword)
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_04_06 - Empty or missing password should return 400")
    @NullAndEmptySource
    public void update_password_after_signup_with_empty_or_missing_password_should_return_400(String password){
        authSteps.setPasswordAfterSignup(token, password)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_05 - Password with spaces should return 400")
    public void update_password_after_signup_with_password_with_spaces_should_return_400(){
        String password = StringVariation.addSpaces(validPassword);

        authSteps.setPasswordAfterSignup(token,password)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_07 - Reused token should return 401")
    public void update_password_after_signup_with_reused_token_should_return_401(){
        String password = StringVariation.addSpaces(validPassword);

        authSteps.setPasswordAfterSignup(token,password)
                .then()
                .statusCode(200);

        authSteps.setPasswordAfterSignup(token,password)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_SIGNUP_08_09 - Short or long password should return 400")
    @ValueSource(strings = {"Abc@123", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    public void update_password_after_signup_with_short_or_long_password_should_return_400(String password){
        authSteps.setPasswordAfterSignup(token,password)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_10 - missing token and password should return 400")
    public void update_password_after_reset_with_missing_token_and_password_should_return_400(){
        authSteps.resetPasswordWithToken(null,null)
                .then()
                .statusCode(400);
    }
}
