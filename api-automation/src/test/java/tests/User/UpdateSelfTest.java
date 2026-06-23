package tests.User;

import core.AuthType;
import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import steps.AuthSteps;
import steps.UserSteps;

import java.util.stream.Stream;

@Epic("USER")
@Feature("Update self")
public class UpdateSelfTest extends UserBaseTest {

    private final UserSteps userSteps = new UserSteps();
    private final AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    public void Setup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_PUT_SELF_01 - Valid update should return 204")
    public void update_self_valid_should_return_204(){
        userSteps.updateSelf(
                        AuthType.AUTH,
                        "Hung",
                        1,
                        "0901234567",
                        "2000-01-01"
                )
                .then()
                .statusCode(204);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_PUT_SELF_02_03_04_05 - Missing fields should return 400")
    @MethodSource("missingFields")
    public void update_self_missing_fields_should_return_400(
            String name, Integer gender, String phone, String dob
    ){
        userSteps.updateSelf(AuthType.AUTH, name, gender, phone, dob)
                .then()
                .statusCode(400);
    }

    static Stream<Arguments> missingFields(){
        return Stream.of(
                Arguments.of(null, 1, "0901234567", "2000-01-01"), // missing name
                Arguments.of("John", null, "0901234567", "2000-01-01"), // missing gender
                Arguments.of("John", 1, null, "2000-01-01"), // missing phone
                Arguments.of("John", 1, "0901234567", null) // missing dob
        );
    }

    @ParameterizedTest
    @Story("Validation")
    @DisplayName("TC_PUT_SELF_06_07_08 - Rmpty fields should return 400")
    @MethodSource("emptyFields")
    public void update_self_empty_fields_should_return_400(
            String name, String phone, String dob
    ){
        userSteps.updateSelf(AuthType.AUTH, name, 1, phone, dob)
                .then()
                .statusCode(400);
    }

    static Stream<Arguments> emptyFields(){
        return Stream.of(
                Arguments.of("", "0901234567", "2000-01-01"),
                Arguments.of("John", "", "2000-01-01"),
                Arguments.of("John", "0901234567", "")
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_PUT_SELF_09 - Invalid gender should return 400")
    public void update_self_invalid_gender_should_return_400(){
        userSteps.updateSelf(
                        AuthType.AUTH,
                        "John",
                        999,
                        "0901234567",
                        "2000-01-01"
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_PUT_SELF_10 - Invalid token should return 401")
    public void update_self_invalid_token_should_return_401(){
        userSteps.updateSelf(
                        AuthType.INVALID,
                        "John",
                        1,
                        "0901234567",
                        "2000-01-01"
                )
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_PUT_SELF_12 - Malformed token should return 401")
    public void update_self_malformed_token_should_return_401(){
        userSteps.updateSelf(
                        AuthType.MALFORMED,
                        "John",
                        1,
                        "0901234567",
                        "2000-01-01"
                )
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_PUT_SELF_13 - Logged token should return 401")
    public void update_self_logged_out_token_should_return_401(){
        authSteps.logout(AuthType.AUTH)
                .then()
                .statusCode(204);

        userSteps.updateSelf(
                        AuthType.AUTH,
                        "John",
                        1,
                        "0901234567",
                        "2000-01-01"
                )
                .then()
                .statusCode(401);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_PUT_SELF_14 - Multiple invalid fields should return 400")
    public void update_self_multiple_invalid_fields_should_return_400(){
        userSteps.updateSelf(
                        AuthType.AUTH,
                        "",      // empty name
                        999,     // invalid gender
                        "abc",   // invalid phone
                        "wrong"  // invalid dob
                )
                .then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_PUT_SELF_15 - Invalid phone should return 400")
    @ValueSource(strings = {"abc", "123", "090-123-abc"})
    public void update_self_invalid_phone_should_return_400(String phone){
        userSteps.updateSelf(
                        AuthType.AUTH,
                        "John",
                        1,
                        phone,
                        "2000-01-01"
                )
                .then()
                .statusCode(400);
    }
}
