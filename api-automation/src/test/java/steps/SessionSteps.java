package steps;

import clients.SessionClient;
import core.AuthType;
import helper.AllureStepHelper;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;

import java.util.LinkedHashMap;
import java.util.Map;

public class SessionSteps {

    private final SessionClient sessionClient =
            new SessionClient();

    @Step("Get public event sessions with event id: {eventId}")
    public Response getEventSessions(Integer eventId) {

        return AllureStepHelper.execute(Map.of(
                "event_id", eventId),
                () -> sessionClient.getEventSessions(eventId));
    }

    @Step("Get public event sessions with raw path: {rawEventId}")
    public Response getEventSessionsByRawPath(
            String rawEventId
    ) {

        return AllureStepHelper.execute(Map.of(
                "event_id", rawEventId),
                () -> sessionClient.getEventSessionsByRawPath(rawEventId));
    }

    @Step("Get organizer sessions with auth state: {authType}, event id: {eventId}")
    public Response getOrganizerSessions(
            AuthType authType,
            Integer eventId
    ) {

        return AllureStepHelper.execute(Map.of(
                "event_id", eventId),
                () -> sessionClient.getOrganizerSessions(authType, eventId));
    }

    @Step("Get organizer sessions with auth token pair, event id: {eventId}")
    public Response getOrganizerSessions(
            TokenPair token,
            Integer eventId
    ) {

        return AllureStepHelper.execute(Map.of(
                        "event_id", eventId),
                () -> sessionClient.getOrganizerSessions(token, eventId));
    }

    @Step("Get organizer sessions with auth token pair, raw event id: {rawEventId}")
    public Response getOrganizerSessionsByRawPath(
            AuthType authType,
            String rawEventId
    ){
        return AllureStepHelper.execute(Map.of(
                        "event_id", rawEventId),
                () -> sessionClient.getOrganizerSessionsByRawPath(authType, rawEventId));
    }

    @Step("Create sessions with auth state: {authType}, event id: {eventId}")
    public Response createSessions(
            AuthType authType,
            Integer eventId,
            ListSessionsRequest request
    ) {
        Map<String, Object> allureRequest = new LinkedHashMap<>();

        allureRequest.put("event_id", eventId);
        allureRequest.put("body", request);

        return AllureStepHelper.execute(
                allureRequest,
                () -> sessionClient.createSessions(
                        authType,
                        eventId,
                        request
                )
        );
    }

    @Step("Create sessions with auth token, event id: {eventId}")
    public Response createSessions(
            TokenPair tokenPair,
            Integer eventId,
            ListSessionsRequest request
    ) {
        Map<String, Object> allureRequest = new LinkedHashMap<>();

        allureRequest.put("event_id", eventId);
        allureRequest.put("body", request);

        return AllureStepHelper.execute(
                allureRequest,
                () -> sessionClient.createSessions(
                        tokenPair,
                        eventId,
                        request
                )
        );
    }

    @Step("Update sessions with auth state: {authType}, event id: {eventId}")
    public Response updateSessions(
            AuthType authType,
            Integer eventId,
            ListSessionsRequest request
    ) {

        Map<String, Object> allureRequest = new LinkedHashMap<>();

        allureRequest.put("event_id", eventId);
        allureRequest.put("body", request);

        return AllureStepHelper.execute(
                allureRequest,
                () -> sessionClient.updateSessions(
                        authType,
                        eventId,
                        request
                )
        );
    }

    @Step("Update sessions with auth token, event id: {eventId}")
    public Response updateSessions(
            TokenPair tokenPair,
            Integer eventId,
            ListSessionsRequest request
    ) {
        Map<String, Object> allureRequest = new LinkedHashMap<>();

        allureRequest.put("event_id", eventId);
        allureRequest.put("body", request);

        return AllureStepHelper.execute(
                allureRequest,
                () -> sessionClient.updateSessions(
                        tokenPair,
                        eventId,
                        request
                )
        );
    }
}