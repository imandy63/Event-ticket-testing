package tests.Session.Organizer;

import clients.AuthClient;
import core.Account;
import core.AuthType;
import factories.SessionRequestFactory;
import flows.AuthFlow;
import flows.EventFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;
import models.session.request.SessionRequest;
import models.session.request.TicketRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import steps.SessionSteps;
import tests.BaseTest;
import utils.TestDataGenerator;

import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.*;

@Epic("SESSION")
@Feature("Create Sessions")
public class CreateSessionsTest extends BaseTest {
    private final AuthClient authClient = new AuthClient();

    private final SessionSteps sessionSteps =
            new SessionSteps();

    private final AuthFlow authFlow =
            new AuthFlow();

    private final EventFlow eventFlow =
            new EventFlow();

    private TokenPair token;
    private Integer eventId;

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
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_01 - Create single session should return 201")
    void create_single_session_should_return_201() {

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        SessionRequestFactory.validSingleSession()
                );

        response.then()
                .statusCode(201)
                .body("data.sessions.size()", equalTo(1));
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_02 - Create multiple sessions should return 201")
    void create_multiple_sessions_should_return_201() {

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        SessionRequestFactory.validMultipleSessions()
                );

        response.then()
                .statusCode(201)
                .body("data.sessions.size()", equalTo(2));
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_03 - Create multiple ticket types should return 201")
    void create_multiple_ticket_types_should_return_201() {

        TicketRequest ticketA = SessionRequestFactory.validTicket(1);
        TicketRequest ticketB = SessionRequestFactory.validTicket(1);

        SessionRequest session = SessionRequestFactory.validSession(List.of(ticketA, ticketB),5);
        ListSessionsRequest sessions = ListSessionsRequest
                .builder()
                .sessions(List.of(session))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        sessions
                );

        response.then()
                .statusCode(201)
                .body("data.sessions[0].tickets.size()", greaterThan(1));
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_04 - Missing token should return 401")
    void create_sessions_without_token_should_return_401() {

        Response response =
                sessionSteps.createSessions(
                        AuthType.NO_AUTH,
                        eventId,
                        SessionRequestFactory.validSingleSession()
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_05 - Invalid token should return 401")
    void create_sessions_with_invalid_token_should_return_401() {

        Response response =
                sessionSteps.createSessions(
                        AuthType.INVALID,
                        eventId,
                        SessionRequestFactory.validSingleSession()
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_06 - Logged out token should return 401")
    void create_sessions_with_logged_token_should_return_401() {
        authClient.logoutWithoutAllure(AuthType.AUTH)
                .then()
                .statusCode(204);

        Response response =
                sessionSteps.createSessions(
                        AuthType.AUTH,
                        eventId,
                        SessionRequestFactory.validSingleSession()
                );

        response.then()
                .statusCode(401);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_07 - Missing start should return 400")
    void create_sessions_missing_start_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setStart(null);

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_08 - Missing end should return 400")
    void create_sessions_missing_end_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setEnd(null);

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_09 - Invalid datetime should return 400")
    void create_sessions_invalid_datetime_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setStart("abc");

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_CREATE_SESSIONS_10 - Start greater than end should return 400")
    void create_sessions_start_greater_than_end_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setStart(TestDataGenerator.GetDateTimeString(1,1));
        request.getSessions().get(0).setEnd(TestDataGenerator.GetDateTimeString(1,0));

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_CREATE_SESSIONS_11 - Start equal end should return 400")
    void create_sessions_start_equal_end_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setStart(TestDataGenerator.GetDateTimeString(1,1));
        request.getSessions().get(0).setEnd(TestDataGenerator.GetDateTimeString(1,1));

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @NullAndEmptySource
    @DisplayName("TC_CREATE_SESSIONS_12_13 - Empty and missing sessions should return 400")
    void create_sessions_empty_and_missing_sessions_should_return_400(List<SessionRequest> sessions) {
        ListSessionsRequest request = ListSessionsRequest
                .builder()
                .sessions(sessions)
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_14 - Overlapping sessions should return 400")
    void create_sessions_overlapping_should_return_400() {

        TicketRequest ticket = SessionRequestFactory.validTicket(10);
        SessionRequest session = SessionRequestFactory.validSession(List.of(ticket),15);
        SessionRequest secondSession = SessionRequestFactory.validSession(List.of(ticket),15);


        ListSessionsRequest request = ListSessionsRequest
                .builder()
                .sessions(List.of(session, secondSession))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_CREATE_SESSIONS_15 - Duplicate sessions should return 400")
    void create_sessions_duplicate_should_return_400() {

        TicketRequest ticket = SessionRequestFactory.validTicket(10);
        SessionRequest session = SessionRequestFactory.validSession(List.of(ticket),15);
        SessionRequest copy = SessionRequest.builder()
                .build();
        copy.setStart(session.getStart());
        copy.setEnd(session.getEnd());

        copy.setTickets(List.of(ticket));

        ListSessionsRequest request = ListSessionsRequest
                .builder()
                .sessions(List.of(session, copy))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_CREATE_SESSIONS_16 - Session in the past should return 400")
    void create_sessions_in_the_past_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions().get(0).setStart("2025-01-01 00:00:00");
        request.getSessions().get(0).setEnd("2025-01-01 01:00:00");

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @NullAndEmptySource
    @DisplayName("TC_CREATE_SESSIONS_17_18 - Missing or emptyticket type name should return 400")
    void create_sessions_missing_or_empty_ticket_type_name_should_return_400(String ticketName) {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setType_name(ticketName);

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_CREATE_SESSIONS_19 - Missing price should return 400")
    void create_sessions_missing_price_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setPrice(null);

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_20 - Negative price should return 400")
    void create_sessions_negative_price_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setPrice(-100.0);

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @NullSource
    @ValueSource(ints = {5, 999999999})
    @DisplayName("TC_CREATE_SESSIONS_21_22_23 - Missing, less than 10 and too large max_quantity tickets should return 400")
    void create_sessions_with_missing_or_less_than_ten_or_too_large_max_quantity_tickets_should_return_400(Integer max_quantity){
        TicketRequest ticket = SessionRequestFactory.validTicket(10);

        ticket.setMax_quantity(max_quantity);

        SessionRequest session = SessionRequestFactory.validSession(List.of(ticket), 15);

        ListSessionsRequest sessions = ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        sessions
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Validation")
    @DisplayName("TC_CREATE_SESSIONS_24 - Less than 0 max per quantity should return 400")
    void create_sessions_with_less_than_zero_max_per_order_should_return_400(){
        TicketRequest ticket = SessionRequestFactory.validTicket(10);

        ticket.setMax_per_order(-1);

        SessionRequest session = SessionRequestFactory.validSession(List.of(ticket), 15);

        ListSessionsRequest sessions = ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        sessions
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC_CREATE_SESSIONS_25 - Sales start greater than end range should return 400")
    void create_sessions_invalid_sales_range_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_start(TestDataGenerator.GetDateTimeString(2,1));

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_end(TestDataGenerator.GetDateTimeString(2,0));

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business logic")
    @DisplayName("TC_CREATE_SESSIONS_26 - Sales after session start should return 400")
    void create_sessions_with_sales_after_session_start_should_return_400() {

        ListSessionsRequest request =
                SessionRequestFactory.validSingleSession();

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_start(TestDataGenerator.GetDateTimeString(100,0));

        request.getSessions()
                .get(0)
                .getTickets()
                .get(0)
                .setTicket_sales_end(TestDataGenerator.GetDateTimeString(100,1));

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        request
                );

        response.then()
                .statusCode(400);
    }

    @ParameterizedTest
    @Story("Validation")
    @NullAndEmptySource
    @DisplayName("TC_CREATE_SESSIONS_27_28 - Empty and missing tickets should return 400")
    void create_sessions_with_empty_and_missing_tickets_should_return_400(List<TicketRequest> ticket){
        SessionRequest session = SessionRequestFactory.validSession(ticket, 15);

        ListSessionsRequest listSessionsRequest = ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        listSessionsRequest
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_29 - SQL injection should return 400")
    void create_sessions_sql_injection_should_return_400() {

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        SessionRequestFactory.sqlInjectionTicket()
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_CREATE_SESSIONS_30 - XSS should return 400")
    void create_sessions_xss_should_return_400() {

        Response response =
                sessionSteps.createSessions(
                        token,
                        eventId,
                        SessionRequestFactory.xssTicket()
                );

        response.then()
                .statusCode(400);
    }

    @Test
    @Story("Business Logic")
    @DisplayName("TC_CREATE_SESSIONS_32 - Duplicate ticket names should return 400")
    void create_sessions_duplicate_ticket_names_should_return_400(){
        TicketRequest ticket1 = SessionRequestFactory.validTicket(5);
        TicketRequest ticket2 = SessionRequestFactory.validTicket(5);

        ticket2.setType_name(ticket1.getType_name());

        SessionRequest session = SessionRequestFactory.validSession(List.of(ticket1,ticket2),15);

        ListSessionsRequest sessions = ListSessionsRequest.builder().build();

        sessions.setSessions(List.of(session));

        Response response = sessionSteps.createSessions(token, eventId, sessions);

        response.then()
                .statusCode(400);
    }
}