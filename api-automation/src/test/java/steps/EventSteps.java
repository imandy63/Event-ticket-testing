package steps;

import clients.EventClient;
import core.AuthType;
import helper.AllureStepHelper;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.auth.TokenPair;

import java.util.LinkedHashMap;
import java.util.Map;

public class EventSteps {

    private final EventClient eventClient = new EventClient();

//    Public
    @Step("Get public events list")
    public Response getListPublicEvents(
            Integer page,
            Integer pageSize,
            String query,
            String province,
            String dateStart,
            String dateEnd
    ) {

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("page", page);
        request.put("page_size", pageSize);
        request.put("query", query);
        request.put("province", province);
        request.put("date_start", dateStart);
        request.put("date_end", dateEnd);

        return AllureStepHelper.execute(
                request,
                () -> eventClient.getListPublicEvents(
                        page,
                        pageSize,
                        query,
                        province,
                        dateStart,
                        dateEnd
                )
        );
    }

    @Step("Get public event detail with id: {id}")
    public Response getEventDetail(Integer id) {
        return AllureStepHelper.execute(
                Map.of("event_id", id),
                () -> eventClient.getEventDetail(id)
        );
    }

    @Step("Get public event detail with raw id: {id}")
    public Response getEventDetailRawPath(String id) {
        return AllureStepHelper.execute(
                Map.of("event_id", id),
                () -> eventClient.getEventDetailRawPath(id)
        );
    }

//    Organizer
    @Step("Get organizer events with auth state: {authType}")
    public Response getEventsByOrganizer(
            AuthType authType,
            Integer page,
            Integer pageSize
    ) {

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("page", page);
        request.put("page_size", pageSize);

        return AllureStepHelper.execute(request, () -> eventClient.getEventsByOrganizer(
                authType,
                page,
                pageSize
        ));
    }

    @Step("Get organizer event detail with auth state: {authType}, event id: {id}")
    public Response getEventDetailsByOrganizer(
            AuthType authType,
            Integer id
    ) {
        return AllureStepHelper.execute(Map.of("event_id", id),
                () -> eventClient.getEventDetailsByOrganizer(authType, id));
    }

    @Step("Get organizer event detail with token pair, event id: {id}")
    public Response getEventDetailsByOrganizer(
            TokenPair tokenPair,
            Integer id
    ) {
        return AllureStepHelper.execute(Map.of("event_id", id),
                () -> eventClient.getEventDetailsByOrganizer(tokenPair, id));
    }

    @Step("Get organizer event detail with token pair, event id: {id}")
    public Response getEventDetailsByOrganizerByRawId(
            AuthType authType,
            String id
    ) {

        return eventClient.getEventDetailsByOrganizerByRawId(authType, id);
    }

    @Step("Create event with auth state: {authType}")
    public Response createEvent(
            AuthType authType,
            String name,
            String description,
            String province,
            String location
    ) {

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("name",name);
        request.put("description",description);
        request.put("province", province);
        request.put("location", location);

        return AllureStepHelper.execute(request, () -> eventClient.createEvent(
                authType,
                name,
                description,
                province,
                location
        ));
    }

    @Step("Update event with auth state: {authType}, event id: {eventId}")
    public Response updateEvent(
            AuthType authType,
            Integer eventId,
            String name,
            String description,
            String province,
            String location
    ) {
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("event_id",eventId);
        request.put("name",name);
        request.put("description",description);
        request.put("province", province);
        request.put("location", location);

        return AllureStepHelper.execute(request, () -> eventClient.updateEvent(
                authType,
                eventId,
                name,
                description,
                province,
                location
        ));
    }

    @Step("Update event with auth state: {authType}, raw event id: {eventId}")
    public Response updateEventRawPath(
            AuthType authType,
            String eventId,
            String name,
            String description,
            String province,
            String location
    ) {

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("event_id",eventId);
        request.put("name",name);
        request.put("description",description);
        request.put("province", province);
        request.put("location", location);

        return AllureStepHelper.execute(request, () -> eventClient.updateEventRawPath(
                authType,
                eventId,
                name,
                description,
                province,
                location
        ));
    }

    @Step("Update event banner with auth state: {authType}, raw event id: {eventId}")
    public Response updateEventBannerRawPath(
            AuthType authType,
            String eventId,
            String imageUrl,
            String imagePublicId
    ) {
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("event_id",eventId);
        request.put("image_url",imageUrl);
        request.put("image_public_id",imagePublicId);

        return AllureStepHelper.execute(request, () -> eventClient.updateEventBannerRawPath(
                authType,
                eventId,
                imageUrl,
                imagePublicId
        ));
    }

    @Step("Update event banner with auth state: {authType}, event id: {eventId}")
    public Response updateEventBanner(
            AuthType authType,
            Integer eventId,
            String imageUrl,
            String imagePublicId
    ) {

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("event_id",eventId);
        request.put("image_url",imageUrl);
        request.put("image_public_id",imagePublicId);

        return AllureStepHelper.execute(request, () -> eventClient.updateEventBanner(
                authType,
                eventId,
                imageUrl,
                imagePublicId
        ));
    }

    @Step("Submit event with auth state: {authType}, event id: {eventId}")
    public Response submitEvent(
            AuthType authType,
            Integer eventId
    ) {
        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.submitEvent(authType, eventId));
    }

    @Step("Submit event with auth state: {authType}, raw event id: {eventId}")
    public Response submitEventRawPath(
            AuthType authType,
            String eventId
        ){
        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.submitEventRawPath(authType, eventId));
    }

//    Admin
    @Step("Get pending events with auth state: {authType}")
    public Response getPendingEvents(TokenPair tokenPair) {
        return AllureStepHelper.execute(Map.of(
                "token_exist", tokenPair!=null),
                () -> eventClient.getPendingEvents(tokenPair));
    }

    @Step("Publish event with token pair, event id: {eventId}")
    public Response publishEvent(
            TokenPair tokenPair,
            Integer eventId
    ) {
        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.publishEvent(tokenPair, eventId));
    }

    @Step("Publish event with auth token pair, raw event id: {eventId}")
    public Response publishEventRawPath(
            TokenPair tokenPair,
            String eventId){
        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.publishEventRawPath(tokenPair, eventId));
    }

    @Step("Cancel event with token pair, event id: {eventId}")
    public Response cancelEvent(
            TokenPair tokenPair,
            Integer eventId
    ) {

        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.cancelEvent(tokenPair, eventId));
    }

    @Step("Cancel event with token pair, event id: {eventId}")
    public Response cancelEventRawPath(
            TokenPair tokenPair,
            String eventId
    ) {

        return AllureStepHelper.execute(Map.of(
                "event_id", eventId
        ), () -> eventClient.cancelEventRawPath(tokenPair, eventId));
    }
}