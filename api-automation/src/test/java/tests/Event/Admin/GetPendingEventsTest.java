package tests.Event.Admin;

import core.Account;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("EVENT")
@Feature("Admin get pending events")
public class GetPendingEventsTest extends AdminEventBaseTest{

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_PENDING_EVENTS_01 - Get pending events should return 200")
    void get_pending_events_should_return_200() {

        Response response =
                eventSteps.getPendingEvents(token);

        response.then()
                .statusCode(200);

        Assertions.assertNotNull(response.jsonPath().get("data"));
        Assertions.assertNotNull(response.jsonPath().get("data.events"));
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_PENDING_EVENTS_02 - Get pending events with pagination should return 200")
    void get_pending_events_with_pagination_should_return_200() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );
        response.then().statusCode(200);
        Assertions.assertNotNull(response.jsonPath().get("data"));
        Assertions.assertNotNull(response.jsonPath().get("data.events"));
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_PENDING_EVENTS_03 - Page less than 1 should return 400")
    void get_pending_events_with_page_less_than_1_should_return_400() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_PENDING_EVENTS_04 - Page size less than 5 should return 400")
    void get_pending_events_with_page_size_less_than_5_should_return_400() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_PENDING_EVENTS_05 - Page size greater than 40 should return 400")
    void get_pending_events_with_page_size_greater_than_40_should_return_400() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_PENDING_EVENTS_06 - Page size equal 5 should return 200")
    void get_pending_events_with_page_size_equal_5_should_return_200() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_PENDING_EVENTS_07 - Page size equal 40 should return 200")
    void get_pending_events_with_page_size_equal_40_should_return_200() {

        Response response =
                eventSteps.getPendingEvents(
                        token
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_PENDING_EVENTS_08 - Non admin should return 403")
    void get_pending_events_with_non_admin_should_return_403() {

        TokenPair userToken =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        Response response =
                eventSteps.getPendingEvents(userToken);

        response.then()
                .statusCode(403);
    }
}
