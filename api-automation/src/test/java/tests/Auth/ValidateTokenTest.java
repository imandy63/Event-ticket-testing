package tests.Auth;

import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import steps.AuthSteps;
import utils.TestDataGenerator;

@Epic("AUTH")
@Feature("Verify token")
public class ValidateTokenTest extends AuthBaseTest{

    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    TokenPair token;

    @BeforeEach
    public void Setup(){
        String email = TestDataGenerator.RandomEmail();
        token = authFlow.completeSignup(email, validPassword);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_VALIDATE_TOKEN_01 - Valid token should return 200 + user_id")
    public void validate_token_with_valid_token_should_return_200_and_user_id(){
        Response response = authSteps.validate(token.getAccessToken(), validClientId);

        response.then().statusCode(200);

        Assertions.assertNotNull(response.jsonPath().getString("data.user_id"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_VALIDATE_TOKEN_02 - Invalid token should return 401")
    public void validate_token_with_invalid_token_should_return_401(){
        authSteps.validate("invalid_token", validClientId)
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_VALIDATE_TOKEN_04 - Logged out token should return 401")
    public void validate_token_with_logged_out_token_should_return_401(){
        TokenManager.setToken(token);

        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(204);

        authSteps.validate(token.getAccessToken(), validClientId)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_VALIDATE_TOKEN_05_06 - empty or missing token should return 401")
    @NullAndEmptySource
    public void validate_token_with_empty_or_missing_token_should_return_401(String token){
        authSteps.validate(token, validClientId)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_VALIDATE_TOKEN_07 - Invalid client id should return 401")
    public void validate_token_with_invalid_client_id_should_return_401(){
        authSteps.validate(token.getAccessToken(), "invalid_client_id")
                .then()
                .statusCode(401);
    }
}
