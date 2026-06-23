package tests.Event.Organizer;

import core.Account;
import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.EventSteps;
import tests.BaseTest;

@Epic("EVENT")
@Feature("Organizer get events")
public class OrganizerGetEventsTest extends BaseTest {

    private final EventSteps eventSteps =
            new EventSteps();

    private final AuthFlow authFlow =
            new AuthFlow();

    private TokenPair token;

    @BeforeEach
    void setup() {
        token =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        TokenManager.setToken(token);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_01 - Get organizer events should return 200")
    void get_organizer_events_should_return_200() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.AUTH,
                        null,
                        null
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_02 - Valid pagination should return 200")
    void get_organizer_events_with_valid_pagination_should_return_200() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.AUTH,
                        1,
                        10
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_03 -Page less than 1 should return 400")
    void get_organizer_events_with_page_less_than_1_should_return_400() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.AUTH,
                        0,
                        10
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_04 - Page size less than 5 should return 400")
    void get_organizer_events_with_page_size_less_than_5_should_return_400() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.AUTH,
                        1,
                        1
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_05 - Page size greater than 40 should return 400")
    void get_organizer_events_with_page_size_greater_than_40_should_return_400() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.AUTH,
                        1,
                        50
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_BY_ORGANIZER_06 - Invalid token should return 401")
    void get_organizer_events_with_invalid_token_should_return_401() {

        Response response =
                eventSteps.getEventsByOrganizer(
                        AuthType.INVALID,
                        null,
                        null
                );

        response.then()
                .statusCode(401);
    }
}
