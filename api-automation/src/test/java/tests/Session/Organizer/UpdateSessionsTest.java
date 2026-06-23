package tests.Session.Organizer;

import core.Account;
import core.AuthType;
import core.TokenManager;
import factories.SessionRequestFactory;
import flows.AuthFlow;
import flows.EventFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import mappers.SessionMapper;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;
import models.session.response.ListSessionsResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import steps.SessionSteps;
import tests.BaseTest;
import utils.TestDataGenerator;

import java.util.ArrayList;

@Epic("SESSION")
@Feature("Update Sessions")
public class UpdateSessionsTest extends BaseTest {

    private final SessionSteps sessionSteps =
            new SessionSteps();

    private final AuthFlow authFlow =
            new AuthFlow();

    private final EventFlow eventFlow =
            new EventFlow();

    private TokenPair token;
    private Integer eventId;
    ListSessionsRequest createdSessions;

    @BeforeEach
    void setup() {
        token =
                authFlow.login(
                        Account.getStaticUserEmail(),
                        Account.getStaticUserPassword()
                );

        eventId =
                eventFlow.createDraftEvent(
                        token
                );

        ListSessionsRequest newSessions = SessionRequestFactory.validMultipleSessions();
        sessionSteps.createSessions(token, eventId, newSessions)
                .then()
                .statusCode(201);

        Response response = sessionSteps.getOrganizerSessions(token, eventId);
        ListSessionsResponse sessions = response.jsonPath().getObject("data", ListSessionsResponse.class);

        createdSessions = SessionMapper.toUpdateRequest(sessions);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_01 - valid update should return 200")
    void update_sessions_valid_request_should_return_200() {

        createdSessions.getSessions()
                .get(0)
                .setStart(
                        TestDataGenerator.GetDateTimeString(5, 1)
                );

        createdSessions.getSessions()
                .get(0)
                .setEnd(
                        TestDataGenerator.GetDateTimeString(5, 3)
                );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        ListSessionsResponse sessions = response.jsonPath().getObject("data", ListSessionsResponse.class);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(sessions.getSessions());
        Assertions.assertNotNull(sessions.getEvent_id());
        Assertions.assertNotNull(sessions.getSessions().get(0).getSession_id());
        Assertions.assertNotNull(sessions.getSessions().get(0).getTickets().get(0).getTicket_id());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_02 - Valid update session ticket info should return 200")
    void update_sessions(){
        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setPrice(999.5);

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setMax_quantity(999);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        ListSessionsResponse sessions =
                response.jsonPath()
                        .getObject(
                                "data",
                                ListSessionsResponse.class
                        );

        Assertions.assertEquals(
                200,
                response.statusCode()
        );

        Assertions.assertEquals(
                "999.5",
                sessions.getSessions()
                        .get(0)
                        .getTickets()
                        .get(0)
                        .getPrice());

        Assertions.assertEquals(
                999,
                sessions.getSessions()
                        .get(0)
                        .getTickets()
                        .get(0)
                        .getMax_quantity());
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_03 - add new ticket type should return 200")
    void update_sessions_add_new_ticket_should_return_200() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .add(
                        SessionRequestFactory.validTicket(10)
                );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(200);

        ListSessionsResponse sessions =
                response.jsonPath()
                        .getObject(
                                "data",
                                ListSessionsResponse.class
                        );

        Assertions.assertEquals(
                2,
                sessions.getSessions()
                        .get(0)
                        .getTickets()
                        .size()
        );
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_04 - update multiple sessions should return 200")
    void update_multiple_sessions_should_return_200() {

        createdSessions.getSessions()
                .forEach(session -> {
                    session.setStart(
                            TestDataGenerator.GetDateTimeString(5, 1)
                    );

                    session.setEnd(
                            TestDataGenerator.GetDateTimeString(5, 3)
                    );
                });

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(200);

        ListSessionsResponse sessions =
                response.jsonPath()
                        .getObject(
                                "data",
                                ListSessionsResponse.class
                        );

        Assertions.assertEquals(
                2,
                sessions.getSessions().size()
        );
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_05 - Add new session with session id 0 should return 200")
    void update_sessions_add_new_session_should_return_200() {

        createdSessions.getSessions()
                .add(
                        SessionRequestFactory
                                .validSingleSession()
                                .getSessions()
                                .get(0)
                );

        createdSessions.getSessions()
                .get(2)
                .setSession_id(0L);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(200);

        ListSessionsResponse sessions =
                response.jsonPath()
                        .getObject(
                                "data",
                                ListSessionsResponse.class
                        );

        Assertions.assertEquals(
                3,
                sessions.getSessions().size()
        );
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_06 - Update ticket quantity should return 200")
    void update_sessions_update_session_ticket_quantity_should_return_200() {

        createdSessions.getSessions()
                .add(
                        SessionRequestFactory
                                .validSingleSession()
                                .getSessions()
                                .get(0)
                );

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setMax_quantity(100);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(200);

        ListSessionsResponse sessions =
                response.jsonPath()
                        .getObject(
                                "data",
                                ListSessionsResponse.class
                        );

        Assertions.assertEquals(
                100,
                sessions.getSessions().get(0).getTickets().get(0).getMax_quantity()
        );
    }

    @ParameterizedTest
    @Story("Security")
    @EnumSource(
            value = AuthType.class,
            names = {
                    "NO_AUTH",
                    "INVALID"
            }
    )
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_07_08 - Missing and invalid token should return 401")
    void update_sessions_without_token_should_return_401(AuthType authType) {

        Response response =
                sessionSteps.updateSessions(
                        authType,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Security    ")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_09 - Update another organizer event should return 403")
    void update_another_organizer_session_should_return_403() {

        authFlow.createAndLoginUser();

        Response response =
                sessionSteps.updateSessions(
                        TokenManager.getTokenPair(),
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                403,
                response.statusCode()
        );
    }

    @Test
    @Story("Negative")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_10 - Session id not found should return 404")
    void update_session_not_found_session_should_return_404() {

        createdSessions.getSessions()
                .get(0)
                .setSession_id(999999L);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                404,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_11 - Event not exist should return 404")
    void update_session_event_not_exist_should_return_404() {

        int notExistEventId = 999999;

        createdSessions.getSessions()
                .get(0)
                .setSession_id(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        notExistEventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_13 - Missing session id should return 400")
    void update_session_missing_session_id_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setSession_id(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_14 - Invalid datetime format should return 400")
    void update_session_invalid_datetime_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setStart("abc");

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_15 - Start greater than end should return 400")
    void update_sessions_start_greater_than_end_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setStart(
                        TestDataGenerator.GetDateTimeString(10, 5)
                );

        createdSessions.getSessions()
                .get(0)
                .setEnd(
                        TestDataGenerator.GetDateTimeString(10, 1)
                );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_16 - Empty sessions array should return 400")
    void update_session_sessions_empty_sessions_should_return_400() {

        createdSessions.setSessions(
                new ArrayList<>()
        );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_17 - Missing sessions field should return 400")
    void update_session_sessions_missing_sessions_field_should_return_400() {

        createdSessions.setSessions(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_18 - Missing session start should return 400")
    void update_session_sessions_missing_start_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setStart(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_19 - Missing session end should return 400")
    void update_session_sessions_missing_end_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setEnd(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_20 - Missing tickets field should return 400")
    void update_session_sessions_missing_tickets_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setTickets(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_21 - Empty ticket list should return 400")
    void update_session_sessions_empty_ticket_list_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .setTickets(new ArrayList<>());

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_22 - Missing ticket type name should return 400")
    void update_session_sessions_missing_ticket_type_name_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setType_name(null);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_23 - Negative ticket price should return 400")
    void update_session_sessions_negative_ticket_price_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setPrice(-100.0);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_24 - ticket quantity below minimum should return 400")
    void update_session_sessions_ticket_quantity_below_minimum_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setMax_quantity(1);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_25 - ticket quantity too large should return 400")
    void update_session_sessions_ticket_quantity_too_large_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setMax_quantity(99999999);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_UPDATE_SESSIONS_26 - Invalid ticket sales datetime should return 400")
    void update_session_sessions_invalid_ticket_sales_datetime_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_start("abc");

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_UPDATE_SESSIONS_27 - Ticket sales end before start should return 400")
    void update_session_sessions_ticket_sales_end_before_start_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_start(
                        TestDataGenerator.GetDateTimeString(5, 5)
                );

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_end(
                        TestDataGenerator.GetDateTimeString(5, 1)
                );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_29 - SQL injection ticket name should return 400")
    void update_session_sessions_sql_injection_ticket_name_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setType_name("' OR 1=1 --");

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_30 - XSS description should return 400")
    void update_session_sessions_xss_payload_should_return_400() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setDescription("<script>alert(1)</script>");

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Localization")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("TC_UPDATE_SESSIONS_31 - Vietnamese characters should return 200")
    void update_session_vietnamese_characters_should_return_200() {

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setType_name("Vé Việt Nam");

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setDescription("Chữ Tiếng Việt");

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        response.then()
                .statusCode(200);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_UPDATE_SESSIONS_32 - Duplicate ticket type names should return 400")
    void update_session_sessions_duplicate_ticket_type_should_return_400() {

        String duplicatedName = "VIP";

        createdSessions.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setType_name(duplicatedName);

        createdSessions.getSessions()
                .get(1)
                .getTickets()
                .get(0)
                .setType_name(duplicatedName);

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_UPDATE_SESSIONS_33 - Duplicate session datetime should return 400")
    void update_session_sessions_duplicate_session_datetime_should_return_400() {

        String start =
                TestDataGenerator.GetDateTimeString(10, 1);

        String end =
                TestDataGenerator.GetDateTimeString(10, 3);

        createdSessions.getSessions()
                .forEach(session -> {
                    session.setStart(start);
                    session.setEnd(end);
                });

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_34 - Response structure should be valid")
    void update_session_sessions_response_structure_should_be_valid() {

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        ListSessionsResponse sessions = response.jsonPath().getObject("data", ListSessionsResponse.class);

        Assertions.assertEquals(200, response.statusCode());
        Assertions.assertNotNull(sessions.getSessions());
        Assertions.assertNotNull(sessions.getEvent_id());
        Assertions.assertNotNull(sessions.getSessions().get(0).getSession_id());
        Assertions.assertNotNull(sessions.getSessions().get(0).getTickets().get(0).getTicket_id());
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_SESSIONS_35 - Update sessions when event is not draft should return 400")
    void update_session_sessions_when_event_not_draft_should_return_400() {

        eventFlow.SubmitEvent(
                token,
                eventId
        );

        createdSessions.getSessions()
                .get(0)
                .setStart(
                        TestDataGenerator.GetDateTimeString(5, 1)
                );

        createdSessions.getSessions()
                .get(0)
                .setEnd(
                        TestDataGenerator.GetDateTimeString(5, 3)
                );

        Response response =
                sessionSteps.updateSessions(
                        token,
                        eventId,
                        createdSessions
                );

        Assertions.assertEquals(
                400,
                response.statusCode()
        );
    }
}
