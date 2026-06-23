package clients;

import core.ApiRoutes;
import core.AuthType;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;

import java.util.List;
import java.util.Map;

public class SessionClient extends BaseClient {

    public SessionClient() {
        this.BASE_URI = ApiRoutes.EVENT_SERVICE;
    }

    // PUBLIC APIs
    public Response getEventSessions(Integer eventId) {

        return allureJsonRequest()
                .pathParam("event_id", eventId)
                .when()
                .get("/events/{event_id}/sessions");
    }

    public Response getEventSessionsByRawPath(String rawEventId) {

        return allureJsonRequest()
                .when()
                .get("/events/" + rawEventId + "/sessions");
    }

    // ORGANIZER APIs
    public Response getOrganizerSessions(
            AuthType authType,
            Integer eventId
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .when()
                .get("/organizer/events/{event_id}/sessions");
    }

    public Response getOrganizerSessions(
            TokenPair tokenPair,
            Integer eventId
    ) {

        return allureJsonRequest(tokenPair)
                .pathParam("event_id", eventId)
                .when()
                .get("/organizer/events/{event_id}/sessions");
    }

    public Response getOrganizerSessionsByRawPath(AuthType authType,String rawEventId) {
        return allureJsonRequest(authType)
                .when()
                .get("/events/" + rawEventId + "/sessions");
    }

    public Response createSessions(
            TokenPair tokenPair,
            Integer eventId,
            ListSessionsRequest request
    ) {

        return allureJsonRequest(tokenPair)
                .pathParam("event_id", eventId)
                .body(request)
                .when()
                .post("/organizer/events/{event_id}/sessions");
    }

    public Response createSessionsWithoutAllure(
            TokenPair tokenPair,
            Integer eventId,
            ListSessionsRequest request
    ) {

        return jsonRequest(tokenPair)
                .pathParam("event_id", eventId)
                .body(request)
                .when()
                .post("/organizer/events/{event_id}/sessions");
    }

    public Response createSessions(
            AuthType authType,
            Integer eventId,
            ListSessionsRequest request
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(request)
                .when()
                .post("/organizer/events/{event_id}/sessions");
    }

    public Response updateSessions(
            AuthType authType,
            Integer eventId,
            ListSessionsRequest request
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(request)
                .when()
                .put("/organizer/events/{event_id}/sessions");
    }

    public Response updateSessions(
            TokenPair tokenPair,
            Integer eventId,
            ListSessionsRequest request
    ) {

        return allureJsonRequest(tokenPair)
                .pathParam("event_id", eventId)
                .body(request)
                .when()
                .put("/organizer/events/{event_id}/sessions");
    }
}