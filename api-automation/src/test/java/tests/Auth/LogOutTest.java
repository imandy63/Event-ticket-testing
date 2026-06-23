package tests.Auth;

import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import io.qameta.allure.*;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.AuthSteps;

@Epic("AUTH")
@Feature("Log out")
public class LogOutTest extends AuthBaseTest{

    AuthFlow authFlow = new AuthFlow();
    AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    public void Setup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_LOGOUT_01 - Valid token should return 204")
    public void logout_with_valid_token_should_return_204(){
        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(204);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_LOGOUT_02 - Missing header should return 401")
    public void logout_with_missing_header_should_return_401(){

        authSteps.logout(AuthType.NO_AUTH)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_LOGOUT_03 - Invalid token should return 401")
    public void logout_with_invalid_token_should_return_401(){
        authSteps.logout(AuthType.INVALID)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_LOGOUT_04 - Malformed header should return 401")
    public void logout_with_malformed_header_should_return_401(){

        authSteps.logout(AuthType.MALFORMED)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("TC_LOGOUT_05 - Wrong token scheme should return 401")
    public void logout_with_wrong_token_scheme_should_return_401(){
        authFlow.createAndLoginUser();

        authSteps.logout(AuthType.AUTH_NON_BEARER)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_LOGOUT_06- Log out twice should return 401")
    public void logout_twice_should_return_401(){
        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(204);

        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(401);
    }
}
