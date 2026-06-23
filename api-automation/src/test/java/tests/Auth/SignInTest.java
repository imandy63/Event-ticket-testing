package tests.Auth;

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
import utils.*;

import java.util.Map;

@Epic("AUTH")
@Feature("Sign in")
public class SignInTest extends AuthBaseTest{
    AuthSteps authSteps = new AuthSteps();
    AuthFlow authFlow = new AuthFlow();

    String email;

    @BeforeEach
    public void Setup(){
        email = TestDataGenerator.RandomEmail();
        authFlow.completeSignup(email, validPassword);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_SIGNIN-01 - Valid should return 200 and token")
    public void login_valid_should_return_200_and_token(){

        Response response = authSteps.signIn(email, validPassword);

        Assertions.assertNotNull(response.jsonPath().getString("data.access_token"));
        Assertions.assertNotNull(response.jsonPath().getString("data.refresh_token"));
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_SIGNIN_02 - Wrong password should return 401")
    @ValueSource(strings = {" ", "wrongPassword"})
    public void login_should_return_401(String password){
        Response response = authSteps.signIn(email, password);

        response.then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_SIGNIN_03 - Email not exist should return 401")
    public void signin_with_email_not_exist_should_return_401(){
        String email = TestDataGenerator.RandomEmail();

        Response response = authSteps.signIn(email, validPassword);

        response
                .then()
                .statusCode(401);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_SIGNIN_04_07 - Empty or missing password should return 400")
    @NullAndEmptySource
    public void signin_with_empty_or_missing_password_field_should_return_400(String invalidPassword){

        Response response = authSteps.signIn(email, invalidPassword);

        response
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_SIGNIN_05_06 - Missing or Invalid email format should return 400")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "invalid@.com"})
    public void signin_with_missing_or_invalid_email_format_should_return_400(String email){

        Response response = authSteps.signIn(email, validPassword);

        response
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Security")
    @DisplayName("TC_SIGNIN_08_09 - XSS and SQL injection email should return 400")
    @ValueSource(strings = {"OR 1=1", "<script>alert(1)</script>"})
    public void signin_with_xss_or_sql_injection_email_should_return_400(String invalidPassword){

        Response response = authSteps.signIn(email, invalidPassword);

        response
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Validation")
    @DisplayName("TC_SIGNIN_10 - Case sensitive email should return 200")
    public void signin_with_case_sensitive_email_should_return_200(){

        email = Randomize.caseRandomize(email);

        Response response = authSteps.signIn(email, validPassword);

        response
                .then()
                .statusCode(200);

        Assertions.assertNotNull(response.jsonPath().getString("data.access_token"));
        Assertions.assertNotNull(response.jsonPath().getString("data.refresh_token"));
    }

    @Story("Validation")
    @DisplayName("TC_SIGNIN_11 - Email with spaces should return 400")
    @Test
    public void signin_with_email_with_spaces_should_return_400(){
        email = StringVariation.addSpaces(email);

        Response response = authSteps.signIn(email, validPassword);

        response
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_SIGNIN_12 - Password with spaces should return 400")
    public void signin_with_password_with_spaces_should_return_400(){
        String password = StringVariation.addSpaces(validPassword);

        Response response = authSteps.signIn(email, password);

        response
            .then()
            .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_SIGNIN_13 - Email too long should return 400")
    public void signin_with_long_email_should_return_400(){

        String email = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@gmail.com";

        Response response = authSteps.signIn(email, validPassword);

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_SIGNIN_15 - Missing email and password too long should return 400")
    public void signin_with_missing_email_and_password_should_return_400(){

        Response response = authSteps.signIn(null, null);

        response.then()
                .statusCode(400);
    }
}
