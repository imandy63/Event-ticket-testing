package tests.Auth;

import core.Account;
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
import steps.AuthSteps;
import utils.TestDataGenerator;

@Epic("AUTH")
@Feature("Get Role")
public class GetRoleTest extends AuthBaseTest{

    AuthFlow authFlow = new AuthFlow();
    AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    public void Setup(){
        String email = TestDataGenerator.RandomEmail();

        TokenPair token = authFlow.completeSignup(email, validPassword);

        TokenManager.setToken(token);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_GET_ROLE_01 - Valid token should return 200 + user_role")
    public void get_role_with_valid_token_should_return_200_and_related_user_info(){

        Response response = authSteps.getRole(AuthType.AUTH);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(response.jsonPath().getString("data.user_role"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_GET_ROLE_02 - Valid token should return 200 + user_role is admin")
    public void get_role_for_admin_user_should_return_200_and_user_role(){
        TokenPair token = authFlow.login(Account.getAdminEmail(),Account.getAdminPassword());

        TokenManager.setToken(token);

        Response response = authSteps.getRole(AuthType.AUTH);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(response.jsonPath().getString("data.user_role"));
        Assertions.assertEquals("1", response.jsonPath().getString("data.user_role"));
    }


    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_GET_ROLE_03 - Invalid token should return 401 Unauthorized")
    public void get_role_with_invalid_token_should_return_401_and_related_user_info(){
        authSteps.getRole(AuthType.INVALID)
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_GET_ROLE_04 - Missing header should return 401 Unauthorized")
    public void get_role_with_missing_header_should_return_401(){
        authSteps.getRole(AuthType.NO_AUTH)
                .then()
                .statusCode(401);
    }
}
