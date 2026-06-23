package tests.Session.Organizer;

import core.Account;
import core.AuthType;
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
import utils.TestDataGenerator;

import static org.hamcrest.Matchers.*;

@Epic("SESSION")
@Feature("Get Organizer Sessions")
public class GetOrganizerSessionsTest extends BaseTest {

    private final SessionSteps sessionSteps =
            new SessionSteps();

    private final AuthFlow authFlow =
            new AuthFlow();

    private final EventFlow eventFlow =
            new EventFlow();

    private final SessionFlow sessionFlow =
            new SessionFlow();

    private TokenPair organizerToken;
    private Integer organizerEventId;

    @BeforeEach
    void setup() {

        organizerToken =
                authFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());

        organizerEventId =
                eventFlow.createDraftEvent(
                        organizerToken
                );

        sessionFlow.createSessionsFlow(organizerToken, organizerEventId, SessionRequestFactory.validMultipleSessions());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_01 - Organizer should get own event sessions successfully")
    void get_sessions_organizer_with_valid_event_should_return_200() {

        Response response =
                sessionSteps.getOrganizerSessions(
                        organizerToken,
                        organizerEventId
                );

        response.then()
                .statusCode(200)
                .body("data.event_id",
                        equalTo(organizerEventId));
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_02 - Missing token should return 401")
    void get_sessions_organizer_without_token_should_return_401() {

        Response response =
                sessionSteps.getOrganizerSessions(
                        AuthType.NO_AUTH,
                        organizerEventId
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_03 - Invalid token should return 401")
    void get_sessions_organizer_with_invalid_token_should_return_401() {

        Response response =
                sessionSteps.getOrganizerSessions(
                        AuthType.INVALID,
                        organizerEventId
                );

        response.then()
                .statusCode(401);


    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_04 - Organizer accessing another organizer event should return 403")
    void get_sessions_organizer_access_other_organizer_event_should_return_403() {
        TokenPair anotherUser =
        authFlow.completeSignup(TestDataGenerator.RandomEmail(), Account.getStaticUserPassword());


        Integer anotherEventId =
                eventFlow.createDraftEvent(
                        anotherUser
                );

        Response response =
                sessionSteps.getOrganizerSessions(
                        organizerToken,
                        anotherEventId
                );

        response.then()
                .statusCode(403);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_05 - Invalid event id should return 400")
    void get_sessions_organizer_with_invalid_event_id_should_return_400() {

        Response response =
                sessionSteps.getOrganizerSessionsByRawPath(
                        AuthType.AUTH,
                        "abc"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_06 - Malformed authorization header should return 401")
    void get_sessions_organizer_with_malformed_token_should_return_401() {

        Response response =
                sessionSteps.getOrganizerSessions(
                        AuthType.MALFORMED,
                        organizerEventId
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_07 - Response structure should be valid")
    void get_sessions_organizer_response_structure_should_be_valid() {
        Response response =
                sessionSteps.getOrganizerSessions(
                        organizerToken,
                        organizerEventId
                );

        response.then()
                .statusCode(200)
                .body("data.event_id",
                        notNullValue())
                .body("data.sessions",
                        notNullValue())
                .body("data.sessions.size()",
                        greaterThanOrEqualTo(0));
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_ORGANIZER_SESSIONS_08 - Event id not exist")
    void get_sessions_event_id_not_exist_should_return_404() {
        Response response =
                sessionSteps.getOrganizerSessions(
                        organizerToken,
                        999999
                );

        response.then()
                .statusCode(404);
    }
}