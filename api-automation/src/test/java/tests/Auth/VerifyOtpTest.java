package tests.Auth;

import clients.AuthClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import steps.AuthSteps;
import utils.AllureAttachment;
import utils.JsonUtils;
import utils.TestDataGenerator;

import java.util.Map;

@Epic("AUTH")
@Feature("Verify otp")
public class VerifyOtpTest extends AuthBaseTest {

    AuthSteps authSteps = new AuthSteps();
    AuthClient authClient = new AuthClient();
    private String email;

    @BeforeEach
    public void Setup(){
        email = TestDataGenerator.RandomEmail();

        authClient.signUp(email, true)
                .then()
                .statusCode(200);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_VERIFY_OTP_1 - Valid should return 200")
    public void verify_otp_valid_should_return_200(){

        Response response = authSteps.verifyOtp(email, testOtp);

        response
                .then()
                .statusCode(200);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_VERIFY_OTP_2 - Wrong otp should return 401")
    public void verify_otp_with_wrong_otp_should_return_401(){

        String otp = "000000";

        Response response = authSteps.verifyOtp(email, otp);

        response
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_VERIFY_OTP_03 - Otp with letters should return 400")
    public void verify_otp_with_letters_should_return_400(){

        String otp = "12345a";

        Response response = authSteps.verifyOtp(email, otp);

        response
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_VERIFY_OTP_05_06 - Empty or missing otp should return 400")
    @NullAndEmptySource
    public void verify_otp_missing_or_empty_should_return_400(String invalidOtp){
        authSteps.verifyOtp(email, invalidOtp)
                .then()
                .statusCode(400);
    }
}
