package tests.Auth;

import clients.AuthClient;
import flows.AuthFlow;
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
import utils.StringVariation;
import utils.TestDataGenerator;

@Epic("AUTH")
@Feature("Update password after reset")
public class UpdatePasswordAfterResetTest extends AuthBaseTest {

    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    AuthClient authClient = new AuthClient();

    private String token;
    private String email;

    private final String newPassword = "Def@5678";

    @BeforeEach
    public void Setup(){
        email = TestDataGenerator.RandomEmail();

        authFlow.completeSignup(email, validPassword);

        authClient.resetPasswordWithoutAllure(email, true)
                .then()
                .statusCode(200);

        Response verifyRes = authClient.verifyOtpWithoutAllure(email,testOtp);

        token = verifyRes.jsonPath().getString("data.token");

        Assertions.assertNotNull(token);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_01 - Valid token should return 200")
    public void update_password_after_reset_valid_should_return_200(){
        authSteps.resetPasswordWithToken(token, validPassword)
                .then()
                .statusCode(200);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_02 - Invalid token should return 401")
    public void update_password_after_signup_with_invalid_token_should_return_401(){
        authSteps.resetPasswordWithToken("invalid_token", newPassword)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_03 - Empty token should return 400")
    @NullAndEmptySource
    public void update_password_after_reset_with_empty_token_should_return_400(String token){
        authSteps.resetPasswordWithToken(token, validPassword)
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_04_06 - Empty or missing password should return 400")
    @NullAndEmptySource
    public void update_password_after_reset_with_empty_or_missing_password_should_return_400(String password){
        authSteps.resetPasswordWithToken(token, password)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_05 - Password with trim spaces should return 400")
    public void update_password_after_reset_with_password_with_spaces_should_return_400(){

        String password = StringVariation.addSpaces(newPassword);

        authSteps.resetPasswordWithToken(token,password)
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_07 - Reused token should return 401")
    public void update_password_after_reset_with_reused_token_should_return_401(){
        authSteps.resetPasswordWithToken(token,newPassword)
                .then()
                .statusCode(200);

        authSteps.resetPasswordWithToken(token,newPassword)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_RESET_08_09 - Short or long password should return 400")
    @ValueSource(strings = {"Abc@123", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    public void update_password_after_reset_with_short_or_long_password_should_return_400(String password){
        authSteps.resetPasswordWithToken(token,password)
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
