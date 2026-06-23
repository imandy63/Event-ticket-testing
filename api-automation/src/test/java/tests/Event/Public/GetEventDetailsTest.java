package tests.Event.Public;

import core.Account;
import flows.AuthFlow;
import flows.EventFlow;
import io.qameta.allure.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.runner.Request;
import steps.EventSteps;
import tests.BaseTest;

@Epic("EVENT")
@Feature("Get Event Details")
public class GetEventDetailsTest extends BaseTest {
    static EventFlow eventFlow = new EventFlow();
    static Integer eventId;

    AuthFlow authFlow = new AuthFlow();

    EventSteps eventSteps = new EventSteps();

    @BeforeAll
    public static void setup(){
        eventId = eventFlow.createPublishedEvent();
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_01 - Valid event id should return 200 and event info")
    public void get_event_details_with_valid_event_id_should_return_200_and_event_info(){
        Response response = eventSteps.getEventDetail(eventId);

        response.then()
                .statusCode(200);

        JsonPath responseBody = response.jsonPath();

        Assertions.assertNotNull(responseBody.getString("data.id"));
        Assertions.assertNotNull(responseBody.getString("data.name"));
    }

    @Test
    @Story("Negative")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_02 - Invalid event id should return 400")
    public void get_event_details_with_invalid_event_id_should_return_400(){

        Response response =
                eventSteps.getEventDetailRawPath(
                        "randomid123"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Negative")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_03 - Event not exist should return 404")
    public void get_event_details_with_not_existing_event_should_return_404(){

        Response response =
                eventSteps.getEventDetail(
                        999999999
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_GET_EVENT_DETAILS_04 - Draft event should return 404")
    public void get_event_details_with_draft_event_should_return_404(){

        TokenPair token = authFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());
        int eventId = eventFlow.createDraftEvent(token);

        Response response =
                eventSteps.getEventDetail(
                        eventId
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENT_DETAILS_05 - SQL injection should return 400")
    public void get_event_details_with_sql_injection_should_return_400(){

        Response response =
                eventSteps.getEventDetailRawPath(
                        "1' OR '1'='1"
                );

        response.then()
                .statusCode(400);
    }
}
