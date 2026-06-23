package tests.Event.Organizer;

import core.Account;
import core.AuthType;
import core.TokenManager;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.EventSteps;
import flows.AuthFlow;
import flows.EventFlow;
import tests.BaseTest;

import static org.hamcrest.Matchers.*;

@Epic("EVENT")
@Feature("Organizer submit Event")
public class SubmitEventTest extends BaseTest {

    private final EventSteps eventSteps =
            new EventSteps();

    private final EventFlow eventFlow =
            new EventFlow();

    private final AuthFlow authFlow =
            new AuthFlow();

    private TokenPair token;

    private Integer eventId;

    @BeforeEach
    void setup() {

        token =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        TokenManager.setToken(token);

        eventId =
                eventFlow.createDraftEvent(
                        token
                );
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_SUBMIT_EVENT_01 - Valid event id should return 204")
    void submit_event_valid_event_id_should_return_204() {

        Response response =
                eventSteps.submitEvent(
                        AuthType.AUTH,
                        eventId
                );

        response.then()
                .statusCode(204);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_SUBMIT_EVENT_02 - Invalid event id should return 400")
    void submit_event_invalid_event_id_should_return_400() {

        Response response =
                eventSteps.submitEventRawPath(
                        AuthType.AUTH,
                        "abc123"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_SUBMIT_EVENT_03 - Empty event id should return 400")
    void submit_event_empty_event_id_should_return_400() {
        Response response =
                eventSteps.submitEventRawPath(
                        AuthType.AUTH,
                        ""
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_SUBMIT_EVENT_04 - Not owned event should return 403 or 404")
    void submit_event_not_owned_event_should_return_403() {
        authFlow.createAndLoginUser();

        Response response =
                eventSteps.submitEvent(
                        AuthType.AUTH,
                        eventId
                );

        Assertions.assertTrue(response.statusCode() == 404 || response.statusCode() == 403);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_SUBMIT_EVENT_05 - Submit submitted event should return 400")
    void submit_already_submitted_event_should_return_400() {

        eventSteps.submitEvent(
                AuthType.AUTH,
                eventId
        ).then().statusCode(204);

        Response response =
                eventSteps.submitEvent(
                        AuthType.AUTH,
                        eventId
                );

        response.then()
                .statusCode(400);
    }

}