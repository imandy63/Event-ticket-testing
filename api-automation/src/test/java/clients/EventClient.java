package clients;

import core.ApiRoutes;
import core.AuthType;
import io.restassured.response.Response;
import models.auth.TokenPair;

import java.util.ArrayList;
import java.util.List;

public class EventClient extends BaseClient {

    public EventClient(){
        this.BASE_URI = ApiRoutes.EVENT_SERVICE;
    }

//    Public
    public Response getListPublicEvents(Integer page,
                                        Integer page_size,
                                        String query,
                                        String province,
                                        String date_start,
                                        String date_end){
        return addParams(allureJsonRequest(),
                "page", page,
                "page_size", page_size,
                "query", query,
                "province", province,
                "date_start", date_start,
                "date_end", date_end)
                .when()
                .get("/events");
    }

    public Response getEventDetail(Integer id) {
        return allureJsonRequest()
                .pathParam("event_id", id)
                .when()
                .get("/events/{event_id}");
    }

    public Response getEventDetailRawPath(String id) {
        return allureJsonRequest()
                .pathParam("event_id", id)
                .when()
                .get("/events/{event_id}");
    }

//    Organizer
    public Response getEventsByOrganizer(AuthType authType, Integer page, Integer page_size
    ) {
        return addParams(allureJsonRequest(authType),
                "page", page,
                "page_size", page_size)
                .when()
                .get("/organizer/events");
    }

    public Response getEventDetailsByOrganizer(AuthType authType, Integer id) {
        return allureJsonRequest(authType)
                .pathParam("event_id", id)
                .when()
                .get("/organizer/events/{event_id}");
    }

    public Response getEventDetailsByOrganizerByRawId(AuthType authType, String id) {
        return allureJsonRequest(authType)
                .pathParam("event_id", id)
                .when()
                .get("/organizer/events/{event_id}");
    }

    public Response getEventDetailsByOrganizer(TokenPair tokenPair, Integer id) {
        return allureJsonRequest(tokenPair)
                .pathParam("event_id", id)
                .when()
                .get("/organizer/events/{event_id}");
    }

    public Response createEventWithoutAllure(
            TokenPair tokenPair,
            String name,
            String description,
            String province,
            String location
    ) {

        return jsonRequest(tokenPair)
                .body(
                        buildBody(
                                "name", name,
                                "description", description,
                                "province", province,
                                "location", location
                        )
                )
                .when()
                .post("/organizer/events");
    }

    public Response createEvent(
            AuthType authType,
            String name,
            String description,
            String province,
            String location
    ) {

        return allureJsonRequest(authType)
                .body(
                        buildBody(
                                "name", name,
                                "description", description,
                                "province", province,
                                "location", location
                        )
                )
                .when()
                .post("/organizer/events");
    }

    public Response updateEvent(
            AuthType authType,
            Integer eventId,
            String name,
            String description,
            String province,
            String location
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(
                        buildBody(
                                "name", name,
                                "description", description,
                                "province", province,
                                "location", location,
                                "image_public_ids", new ArrayList<>()
                        )
                )
                .when()
                .put("/organizer/events/{event_id}");
    }

    public Response updateEventRawPath(
            AuthType authType,
            String eventId,
            String name,
            String description,
            String province,
            String location
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(
                        buildBody(
                                "name", name,
                                "description", description,
                                "province", province,
                                "location", location
                        )
                )
                .when()
                .put("/organizer/events/{event_id}");
    }

    public Response updateEventBannerRawPath(
            AuthType authType,
            String eventId,
            String imageUrl,
            String imagePublicId
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(buildBody("image_url", imageUrl, "image_public_id", imagePublicId))
                .when()
                .put("/organizer/events/{event_id}/banner");
    }

    public Response updateEventBanner(
            AuthType authType,
            Integer eventId,
            String imageUrl,
            String imagePublicId
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .body(buildBody("image_url", imageUrl, "image_public_id", imagePublicId))
                .when()
                .put("/organizer/events/{event_id}/banner");
    }

    public Response submitEventWithoutAllure(
            TokenPair tokenPair,
            Integer eventId
    ) {

        return jsonRequest(tokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/organizer/events/{event_id}/submit");
    }

    public Response submitEvent(
            AuthType authType,
            Integer eventId
    ) {

        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .when()
                .post("/organizer/events/{event_id}/submit");
    }

    public Response submitEventRawPath(
            AuthType authType,
            String eventId
    ){
        return allureJsonRequest(authType)
                .pathParam("event_id", eventId)
                .when()
                .post("/organizer/events/{event_id}/submit");
    }

//    Admin
    public Response getPendingEvents(
            TokenPair tokenPair
    ) {

        return allureJsonRequest(tokenPair)
                .log().all()
                .when()
                .get("/admin/events/pending");
    }

    public Response publishEventRawPath(TokenPair adminTokenPair,
                                        String eventId){
        return allureJsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/publish");
    }

    public Response publishEventWithoutAllure(
            TokenPair adminTokenPair,
            Integer eventId
    ){
        return jsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/publish");
    }

    public Response publishEvent(
            TokenPair adminTokenPair,
            Integer eventId
    ){
        return allureJsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/publish");
    }

    public Response cancelEventWithoutAllure(
            TokenPair adminTokenPair,
            Integer eventId
    ) {

        return jsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/cancel");
    }

    public Response cancelEvent(
            TokenPair adminTokenPair,
            Integer eventId
    ) {

        return allureJsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/cancel");
    }

    public Response cancelEventRawPath(
            TokenPair adminTokenPair,
            String eventId
    ) {

        return allureJsonRequest(adminTokenPair)
                .pathParam("event_id", eventId)
                .when()
                .post("/admin/events/{event_id}/cancel");
    }
}
