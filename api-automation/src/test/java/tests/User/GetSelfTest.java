package tests.User;

import core.AuthType;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import steps.AuthSteps;
import steps.UserSteps;

@Epic("USER")
@Feature("Get self")
public class GetSelfTest extends UserBaseTest{

    UserSteps userSteps = new UserSteps();
    AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    public void Setup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_GET_SELF_01 - valid token should return user info")
    public void get_self_valid_should_return_200(){
        userSteps.getSelf(AuthType.AUTH)
                .then()
                .statusCode(200);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_GET_SELF_02_03_05 - missing or invalid or malformed token should return 401")
    @EnumSource(value = AuthType.class, names = {"NO_AUTH", "INVALID", "MALFORMED"})
    public void get_self_invalid_auth_should_return_401(AuthType authType){
        userSteps.getSelf(authType)
                .then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_GET_SELF_06 - logged out token should return 401")
    public void get_self_logged_out_token_should_return_401(){
        authSteps.logout(AuthType.AUTH);

        Response response = userSteps.getSelf(AuthType.AUTH);

        Assertions.assertEquals(401, response.statusCode());
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_SELF_07 - response structure should be valid")
    public void get_self_should_have_valid_structure(){
        Response response = userSteps.getSelf(AuthType.AUTH);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(response.jsonPath().getString("data.name"));
        Assertions.assertNotNull(response.jsonPath().getString("data.id"));
        Assertions.assertNotNull(response.jsonPath().getString("data.gender"));
        Assertions.assertNotNull(response.jsonPath().getString("data.email"));

    }

    @Test
    @Story("Security")
    @DisplayName("TC_GET_SELF_08 - password should not be exposed")
    public void get_self_should_not_expose_password(){
        Response response = userSteps.getSelf(AuthType.AUTH);
        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNull(response.jsonPath().getString("data.password"));
    }
}
