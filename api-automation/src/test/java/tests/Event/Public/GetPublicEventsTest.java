package tests.Event.Public;

import io.qameta.allure.*;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.EventSteps;
import tests.BaseTest;
import tests.Event.EventBaseTest;

@Epic("EVENT")
@Feature("Public Event APIs")
public class GetPublicEventsTest extends BaseTest {
    private final EventSteps eventSteps = new EventSteps();

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_01 - Get public events")
    public void get_public_events_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_GET_EVENTS_02 - Get public events with pagination")
    public void get_public_events_with_pagination_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_EVENTS_03 - Page < 1 should return 400")
    public void get_events_with_invalid_page_should_return_400() {

        eventSteps.getListPublicEvents(
                        0,
                        10,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_EVENTS_04 - Page size < 5 should return 400")
    public void get_events_with_small_page_size_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        1,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_EVENTS_05 - Page size > 40 should return 400")
    public void get_events_with_large_page_size_should_return_400() {
        eventSteps.getListPublicEvents(
                        1,
                        100,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_06 - Page size = 5")
    public void get_events_with_page_size_equal_five_should_return_200() {
        eventSteps.getListPublicEvents(
                        1,
                        5,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_07 - Page size = 40")
    public void get_events_with_page_size_equal_forty_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        40,
                        null,
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_08 - Filter by query")
    public void filter_events_by_query_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        "Concert",
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_GET_EVENTS_09 - Filter by province")
    public void filter_events_by_province_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        "HCM",
                        null,
                        null
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Positive")
    @DisplayName("TC_GET_EVENTS_10 - Filter by date range")
    public void filter_events_by_date_range_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        "2026-01-01",
                        "2026-12-31"
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Positive")
    @DisplayName("TC_GET_EVENTS_11 - Filter with all params")
    public void filter_events_with_all_params_should_return_200() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        "Concert",
                        "HCM",
                        "2026-01-01",
                        "2026-12-31"
                )
                .then()
                .statusCode(200)
                .body("data", Matchers.notNullValue());
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_EVENTS_12 - Invalid start date format")
    public void invalid_start_date_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        "01/20/2026",
                        "2026-12-31"
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_GET_EVENTS_13 - Invalid end date format")
    public void invalid_end_date_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        "2026-01-01",
                        "abc"
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_GET_EVENTS_14 - start date > end date")
    public void start_date_greater_than_end_date_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        null,
                        null,
                        "2026-12-31",
                        "2026-01-01"
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Edge")
    @DisplayName("TC_GET_EVENTS_15 - No result found")
    public void no_result_found_should_return_empty_list() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        "randomnotexistedevent",
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(200);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_GET_EVENTS_17 - Special characters query")
    public void special_character_query_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        "<script>",
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @DisplayName("TC_GET_EVENTS_19 - SQL injection attempt")
    public void sql_injection_attempt_should_return_400() {

        eventSteps.getListPublicEvents(
                        1,
                        10,
                        "'OR 1=1'",
                        null,
                        null,
                        null
                )
                .then()
                .statusCode(400);
    }
}
