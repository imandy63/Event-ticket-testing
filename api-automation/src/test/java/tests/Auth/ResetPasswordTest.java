package tests.Auth;

import flows.AuthFlow;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeAll;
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
@Feature("Reset password")
public class ResetPasswordTest extends AuthBaseTest{

    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    private String email;

    @BeforeEach
    public void Setup(){
        email = TestDataGenerator.RandomEmail();
        authFlow.completeSignup(email, validPassword);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_RESET_PASSWORD_01 - Email not exist should return 200")
    public void reset_password_valid_should_return_200(){
        authSteps.resetPassword(email, true)
                .then()
                .statusCode(200);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_RESET_PASSWORD_02 - Email not exist should return 404")
    public void reset_password_with_email_not_exist_should_return_404(){
        authSteps.resetPassword("not_exist@gmail.com", true)
                .then()
                .statusCode(404);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_RESET_PASSWORD_03 - Invalid email format should return 400")
    @NullAndEmptySource
    @ValueSource(strings = {"invalid@.com", " "})
    public void reset_password_with_email_not_exist_should_return_400(String email) {
        authSteps.resetPassword(email, true)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_RESET_PASSWORD_04 - Email with spaces should return 200")
    public void reset_password_with_email_with_spaces_should_return_200(){
        email = StringVariation.addSpaces(email);

        authSteps.resetPassword(email, true)
                .then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_RESET_PASSWORD_05 - Email too long should return 400")
    public void reset_password_with_long_email_should_return_400(){
        authSteps.resetPassword("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@gmail.com", true)
                .then()
                .statusCode(400);
    }
}
