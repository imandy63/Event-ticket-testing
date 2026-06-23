package flows;

import clients.EventClient;
import core.Account;
import factories.SessionRequestFactory;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;
import utils.TestDataGenerator;

public class EventFlow {
    EventClient eventClient = new EventClient();
    AuthFlow authFlow = new AuthFlow();
    SessionFlow sessionFlow = new SessionFlow();

    public Integer createDraftEvent(TokenPair tokenPair){
        Response response = eventClient.createEventWithoutAllure(
                tokenPair,
                TestDataGenerator.RandomEventName(),
                "Test Description",
                "HCM",
                "123 Street"
        );;

        response.then().statusCode(201);

        return response.jsonPath().getInt("data.id");
    }

    public Integer createPublishedEvent(){
        TokenPair user = authFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());

        Integer eventId = createDraftEvent(user);
        ListSessionsRequest sessionsRequest = SessionRequestFactory.validMultipleSessions();
        sessionFlow.createSessionsFlow(user, eventId, sessionsRequest);
        SubmitEvent(user, eventId);
        PublishEvent(eventId);

        return eventId;
    }

    public void SubmitEvent(TokenPair tokenPair, Integer eventId){
        Response response = eventClient.submitEventWithoutAllure(tokenPair, eventId);

        response.then()
                .statusCode(204);
    }

    public void PublishEvent(Integer eventId){
        TokenPair admin = authFlow.login(Account.getAdminEmail(), Account.getAdminPassword());
        Response response = eventClient.publishEventWithoutAllure(admin, eventId);
        response.then()
                .statusCode(204);
    }

    public void CancelEvent(Integer eventId){
        TokenPair admin = authFlow.login(Account.getAdminEmail(), Account.getAdminPassword());

        Response response = eventClient.cancelEventWithoutAllure(admin, eventId);
        response.then()
                .statusCode(204);
    }
}
