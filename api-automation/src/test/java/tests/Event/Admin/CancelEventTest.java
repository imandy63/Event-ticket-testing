package tests.Event.Admin;

import core.Account;
import flows.EventFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("EVENT")
@Feature("Admin cancel event")
public class CancelEventTest extends AdminEventBaseTest{
    private final EventFlow eventFlow =
            new EventFlow();

    private Integer pendingEventId;

    @BeforeEach
    void initPendingEvent() {

        TokenPair organizer =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        pendingEventId =
                eventFlow.createDraftEvent(
                        organizer
                );

        eventFlow.SubmitEvent(organizer, pendingEventId);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CANCEL_EVENT_01 - Valid pending event should return 204")
    void cancel_pending_event_should_return_200() {

        Response response =
                eventSteps.cancelEvent(
                        token,
                        pendingEventId
                );

        response.then()
                .statusCode(204);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CANCEL_EVENT_02 - Invalid event id should return 400")
    void cancel_event_with_invalid_event_id_should_return_400() {

        Response response =
                eventSteps.cancelEventRawPath(
                        token,
                        "abc123"
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CANCEL_EVENT_03 - Non pending event should return 404")
    void cancel_non_pending_event_should_return_404() {

        Integer publishedEventId =
                eventFlow.createPublishedEvent();

        Response response =
                eventSteps.cancelEvent(
                        token,
                        publishedEventId
                );

        response.then()
                .statusCode(404);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CANCEL_EVENT_04 - Non admin should return 403")
    void cancel_event_with_non_admin_should_return_403() {

        TokenPair userToken =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        Response response =
                eventSteps.cancelEvent(
                        userToken,
                        pendingEventId
                );

        response.then()
                .statusCode(403);
    }
}
