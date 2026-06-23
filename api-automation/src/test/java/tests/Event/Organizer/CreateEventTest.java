package tests.Event.Organizer;

import core.Account;
import core.AuthType;
import flows.AuthFlow;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import steps.EventSteps;
import tests.BaseTest;
import utils.TestDataGenerator;

import static org.hamcrest.Matchers.*;

@Epic("EVENT")
@Feature("Organizer Create Events")
public class CreateEventTest extends BaseTest {

    private final EventSteps eventSteps =
            new EventSteps();

    private final AuthFlow AUTHFlow =
            new AuthFlow();
    
    @BeforeEach
    void setup() {
        AUTHFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_EVENT_01 - Valid event should return 201")
    void create_event_valid_request_should_return_201() {

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        TestDataGenerator.RandomDescription(),
                        "description",
                        "HCM",
                        "123 street"
                );

        response.then()
                .statusCode(201)
                .body("data.id", notNullValue());
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_EVENT_02 - Empty event name should return 400")
    void create_event_empty_name_should_return_400() {

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        "",
                        "description",
                        "HCM",
                        "123 street"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_EVENT_03 - empty province should return 400")
    void create_event_empty_province_should_return_400() {

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        "event",
                        "description",
                        "",
                        "123 street"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_CREATE_EVENT_04 - Empty location should return 400")
    void create_event_empty_location_should_return_400() {

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        "event",
                        "description",
                        "HCM",
                        ""
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_CREATE_EVENT_05 - Empty description should return 201")
    void create_event_empty_description_should_return_201() {

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        "event",
                        "",
                        "HCM",
                        "Test location"
                );

        response.then()
                .statusCode(201)
                .body("data.id", notNullValue());
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_EVENT_06 - Duplicate event name should return 409")
    void create_event_duplicate_name_should_return_409() {

        String eventName =
                TestDataGenerator.RandomDescription();

        eventSteps.createEvent(
                AuthType.AUTH,
                eventName,
                "description",
                "HCM",
                "123 street"
        )
                .then()
                .statusCode(201);

        Response response =
                eventSteps.createEvent(
                        AuthType.AUTH,
                        eventName,
                        "description",
                        "HCM",
                        "123 street"
                );

        response.then()
                .statusCode(409);
    }
}