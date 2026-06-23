package flows;

import clients.SessionClient;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.session.request.ListSessionsRequest;
import org.junit.jupiter.api.Assertions;

public class SessionFlow {

    private final SessionClient sessionClient =
            new SessionClient();

    public Response createSessionsFlow(
            TokenPair organizerToken,
            int eventId,
            ListSessionsRequest sessionRequest
    ) {
        Response createSessionResponse =
                sessionClient.createSessionsWithoutAllure(
                        organizerToken,
                        eventId,
                        sessionRequest
                );

        Assertions.assertEquals(
                201,
                createSessionResponse.statusCode()
        );

        return createSessionResponse;
    }
}
