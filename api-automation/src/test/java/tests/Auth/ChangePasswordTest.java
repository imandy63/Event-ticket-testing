package tests.Auth;

import core.AuthType;
import flows.AuthFlow;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import steps.AuthSteps;

@Epic("AUTH")
@Feature("Change password")
public class ChangePasswordTest extends AuthBaseTest{

    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    String validNewPassword = "1234@Abc";

    @BeforeEach
    public void forEachSetup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_PASSWORD_01 - Valid information should return 200")
    public void update_password_with_valid_information_should_return_200(){
        authSteps.changePassword(AuthType.AUTH, validPassword, validNewPassword)
                .then()
                .statusCode(200);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_PASSWORD_02 - Password not match should return 401")
    public void update_password_with_not_match_old_password_should_return_401(){
        authSteps.changePassword(AuthType.AUTH, "wrong_password", validNewPassword)
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_03 - Missing old password should return 400")
    @NullAndEmptySource
    public void update_password_with_missing_old_password_should_return_400(String newPassword){
        authSteps.changePassword(AuthType.AUTH, "", newPassword)
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_04_05 - Missing and empty new password should return 400")
    @NullAndEmptySource
    public void update_password_with_empty_or_missing_new_password_should_return_400(String newPassword){
        authSteps.changePassword(AuthType.AUTH, validPassword, newPassword)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_UPDATE_PASSWORD_06 - Same password should return 400")
    public void update_password_with_same_password_should_return_400(){
        authSteps.changePassword(AuthType.AUTH, validPassword, validPassword)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_PASSWORD_07 - New password too long should return 400")
    public void update_password_with_long_password_should_return_400(){
        authSteps.changePassword(AuthType.AUTH, validPassword, "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaReallyLongPassword")
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_UPDATE_PASSWORD_08 - Invalid header should return 401")
    public void update_password_with_invalid_header_should_return_401(){
        authSteps.changePassword(AuthType.INVALID, validPassword, validNewPassword)
                .then()
                .statusCode(401);
    }

}
