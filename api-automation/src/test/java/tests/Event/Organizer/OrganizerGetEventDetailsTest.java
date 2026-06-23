package tests.Event.Organizer;

import core.Account;
import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import flows.EventFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.EventSteps;
import tests.BaseTest;
import utils.TestDataGenerator;

@Epic("EVENT")
@Feature("Organizer get event details")
public class OrganizerGetEventDetailsTest extends BaseTest {

    private final EventSteps eventSteps =
            new EventSteps();

    private final AuthFlow authFlow =
            new AuthFlow();

    private final EventFlow eventFlow =
            new EventFlow();

    private TokenPair token;
    private int eventId;

    @BeforeEach
    public void setup(){
        token = authFlow.login(
                Account.getStaticUserEmail(),
                Account.getStaticUserPassword()
        );

        TokenManager.setToken(token);

        eventId = eventFlow.createDraftEvent(
                token
        );
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_BY_ORGANIZER_01 - Valid event id should return 200")
    void get_organizer_event_details_with_valid_event_id_should_return_200() {

        Response response =
                eventSteps.getEventDetailsByOrganizer(
                        AuthType.AUTH,
                        eventId
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_BY_ORGANIZER_02 - Invalid event id should return 400")
    void get_organizer_event_details_with_invalid_event_id_should_return_400() {

        Response response =
                eventSteps.getEventDetailsByOrganizerByRawId(
                        AuthType.AUTH,
                        "randomid123"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Negative")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_BY_ORGANIZER_03 - Event not exist should return 404")
    void get_organizer_event_details_with_not_existing_event_should_return_404() {

        Response response =
                eventSteps.getEventDetailsByOrganizer(
                        AuthType.AUTH,
                        99999999
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_BY_ORGANIZER_04 - Not owned event should return 404")
    void get_organizer_event_details_with_not_owned_event_should_return_404() {
        TokenPair newUserToken = authFlow.completeSignup(TestDataGenerator.RandomEmail(), Account.getStaticUserPassword());

        Response response =
                eventSteps.getEventDetailsByOrganizer(
                        newUserToken,
                        eventId
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_BY_ORGANIZER_05 - SQL injection should return 400")
    void get_organizer_event_details_sql_injection_should_return_400() {
        Response response =
                eventSteps.getEventDetailsByOrganizerByRawId(
                        AuthType.AUTH,
                        "OR 1=1"
                );

        response.then()
                .statusCode(400);
    }

}
