package tests.Session.Public;

import core.Account;
import factories.SessionRequestFactory;
import flows.AuthFlow;
import flows.EventFlow;
import flows.SessionFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.SessionSteps;
import tests.BaseTest;

import static org.hamcrest.Matchers.*;

@Epic("SESSION")
@Feature("Public Session APIs")
public class GetEventSessionsTest extends BaseTest {

    private final SessionSteps sessionSteps = new SessionSteps();

    private final EventFlow eventFlow =
            new EventFlow();

    private final SessionFlow sessionFlow =
            new SessionFlow();

    private final AuthFlow authFlow =
            new AuthFlow();

    private TokenPair token;

    @BeforeEach
    public void setupBeforeEach(){
        token = authFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_GET_EVENT_SESSIONS_01 - Valid event ID should return 200 and sessions")
    public void valid_event_id_should_return_sessions() {
        Integer eventId = eventFlow.createPublishedEvent();

        Response response =
                sessionSteps.getEventSessions(eventId);

        response.then()
                .statusCode(200)
                .body("data.sessions", not(empty()));
    }

    @Test
    @Story("Negative")
    @DisplayName("TC_GET_EVENT_SESSIONS_02 - Invalid event ID format should return 400")
    public void invalid_event_id_format_should_return_400() {

        sessionSteps.getEventSessionsByRawPath("abc")
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Negative")
    @DisplayName("TC_GET_EVENT_SESSIONS_03 - Negative event ID should return 400")
    public void negative_event_id_should_return_400() {

        sessionSteps.getEventSessions(-999)
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Negative")
    @DisplayName("TC_GET_EVENT_SESSIONS_04 - Event ID = 0 should return 400")
    public void zero_event_id_should_return_400() {
        sessionSteps.getEventSessions(0)
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Negative")
    @DisplayName("TC_GET_EVENT_SESSIONS_05 - Event not found should return 404")
    public void non_existing_event_should_return_404() {
        sessionSteps.getEventSessions(999999)
                .then()
                .statusCode(404);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Validation")
    @DisplayName("TC_GET_EVENT_SESSIONS_06 - Response structure should be valid")
    void tc_get_event_sessions_07() {

        Integer eventId =
                eventFlow.createDraftEvent(token);

        sessionFlow.createSessionsFlow(
                token,
                eventId,
                SessionRequestFactory.validSingleSession()
        );

        eventFlow.SubmitEvent(token, eventId);

        eventFlow.PublishEvent(eventId);

        Response response =
                sessionSteps.getEventSessions(eventId);

        response.then()
                .statusCode(200)
                .body("data.sessions", not(empty()));
    }


    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_GET_EVENT_SESSIONS_09 - SQL injection event id should return 400")
    void tc_get_event_sessions_10() {

        sessionSteps.getEventSessionsByRawPath("' OR 1=1 --")
                .then()
                .statusCode(400);
    }
}