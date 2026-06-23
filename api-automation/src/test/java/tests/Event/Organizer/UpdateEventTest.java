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
@Feature("Organizer update event")
public class UpdateEventTest extends BaseTest {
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
                eventFlow.createDraftEvent(token);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_01 - valid event information should return 200")
    void update_event_information_valid_request_should_return_200() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "Updated Description",
                        "HCM",
                        "Updated Location"
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_02 - Empty event name should return 400")
    void update_event_information_empty_name_should_return_400() {

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        "",
                        "Description",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_03 - Empty province should return 400")
    void update_event_information_empty_province_should_return_400() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "Description",
                        "",
                        "Location"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_04 - Empty location should return 400")
    void update_event_information_empty_location_should_return_400() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "Description",
                        "HCM",
                        ""
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_05 - Empty description should return 200")
    void update_event_information_empty_description_should_return_200() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_06 - Existed event name should return 409")
    void update_event_information_empty_description_should_return_409() {

        String name = TestDataGenerator.RandomEventName();

        eventSteps.createEvent(
                AuthType.AUTH,
                name,
                "",
                "HCM",
                "Location"
        )
                .then()
                .statusCode(201);

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(409);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_07 - Update not owned event should return 404")
    void update_event_information_not_owned_event_should_return_404() {
        authFlow.createAndLoginUser();
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEvent(
                        AuthType.AUTH,
                        eventId,
                        name,
                        "Description",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_08 - Empty event id should return 400")
    void update_event_information_empty_event_id_should_return_400() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEventRawPath(
                        AuthType.AUTH,
                        "",
                        name,
                        "Description",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_UPDATE_EVENT_INFORMATION_09 - Invalid event id format should return 400")
    void update_event_information_invalid_event_id_format_should_return_400() {
        String name = TestDataGenerator.RandomEventName();

        Response response =
                eventSteps.updateEventRawPath(
                        AuthType.AUTH,
                        "abc123",
                        name,
                        "Description",
                        "HCM",
                        "Location"
                );

        response.then()
                .statusCode(400);
    }
}
