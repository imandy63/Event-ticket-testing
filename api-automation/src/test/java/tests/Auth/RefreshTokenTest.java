package tests.Auth;

import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.AuthSteps;

@Epic("AUTH")
@Feature("Refresh token")
public class RefreshTokenTest extends AuthBaseTest {

    AuthFlow authFlow = new AuthFlow();
    AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    public void Setup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_REFRESH_TOKEN_01 - Valid token should return 200 + new token pair")
    public void refresh_token_with_valid_token_should_return_200_and_new_token(){

        Response response = authSteps.refreshToken(TokenManager.getRefreshToken());

        response.then().statusCode(200);

        Assertions.assertNotNull(response.jsonPath().getString("data.access_token"));
        Assertions.assertNotNull(response.jsonPath().getString("data.refresh_token"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_REFRESH_TOKEN_02 - Invalid token should return 401")
    public void refresh_token_with_invalid_token_should_return_401(){
        authSteps.refreshToken("invalid_token")
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_REFRESH_TOKEN_04 - Logged out token should return 401")
    public void refresh_token_with_missing_header_should_return_401(){
        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(204);

        authSteps.refreshToken(TokenManager.getRefreshToken())
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_REFRESH_TOKEN_05 - Reuse token should return 401")
    public void refresh_token_with_reused_token_should_return_401(){
        String refreshToken = TokenManager.getRefreshToken();

        Response response = authSteps.refreshToken(refreshToken);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(response.jsonPath().getString("data.access_token"));
        Assertions.assertNotNull(response.jsonPath().getString("data.refresh_token"));

        authSteps.refreshToken(refreshToken)
                .then()
                .statusCode(401);
    }
}
