package tests.Auth;

import flows.AuthFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import steps.AuthSteps;
import utils.TestDataGenerator;

@Epic("AUTH")
@Feature("Sign up")
public class SignUpTest extends AuthBaseTest {
    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_SIGNUP_01 - Valid should return 200")
    void signup_valid_should_return_200(){
        String email = TestDataGenerator.RandomEmail();

        Response response = authSteps.signUp(email, true);

        response.then()
                .statusCode(200);

    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Business logic")
    @DisplayName("TC_SIGNUP_02 - Signup with existed email should return 409 Conflict")
    void signup_existed_email_should_return_409() {
        String email = TestDataGenerator.RandomEmail();

        authFlow.completeSignup(email, validPassword);

        Response response =authSteps.signUp(email, true);

        response
                .then()
                .statusCode(409);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_SIGNUP_03_04 - Signup with invalid email should return 400 Bad Request")
    @ValueSource(strings = {"invalid@.com"})
    void signup_invalid_email_should_return_400(String email){
        Response response = authSteps.signUp(email, true);

        response
                .then().statusCode(400);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_SIGNUP_05 - Signup with empty or missing email should return 400 Bad Request")
    @NullAndEmptySource
    void signup_with_missing_or_empty_email_should_return_400(String email) {
        Response response = authSteps.signUp(email, true);

        response
                .then().statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_SIGNUP__06_07 - Signup with trim spaces and too long email should return 400 Bad Request")
    @ValueSource(strings = {" test@gmail.com ", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@gmail.com"})
    void signup_emai_too_long_and_trim_spaces_should_return_400(String email) {
        Response response = authSteps.signUp(email, true);

        response
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_SIGNUP_09 - Signup with special characters should return 400 Bad Request")
    void signup_special_characters_should_return_400(){
        String email = "<script>@gmail.com";

        Response response = authSteps.signUp(email, true);

        response
                .then()
                .statusCode(400);
    }
}
