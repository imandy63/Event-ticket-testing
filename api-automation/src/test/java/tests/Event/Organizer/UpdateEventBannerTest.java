package tests.Event.Organizer;

import core.Account;
import core.AuthType;
import core.TokenManager;
import flows.AuthFlow;
import flows.EventFlow;
import flows.UploadFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.upload.UploadResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.EventSteps;
import tests.BaseTest;

@Epic("EVENT")
@Feature("Organizer update event banner")
public class UpdateEventBannerTest extends BaseTest {
    private final UploadFlow uploadFlow = new UploadFlow();
    private final EventFlow eventFlow = new EventFlow();
    private final AuthFlow authFlow = new AuthFlow();

    private final EventSteps eventSteps = new EventSteps();

    TokenPair token;
    UploadResponse uploadResponse;

    int event_id;

    @BeforeEach
    public void Setup(){
        token = authFlow.login(Account.getStaticUserEmail(), Account.getStaticUserPassword());

        TokenManager.setToken(token);

        uploadResponse = uploadFlow.uploadImageGetUrlAndPublicId(AuthType.AUTH);

        event_id = eventFlow.createDraftEvent(token);
    }

    @Test
    @Story("Positive")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_01 - Valid should return 200")
    public void update_event_banner_valid_should_return_200_and(){
        Response response = eventSteps.updateEventBanner(AuthType.AUTH, event_id, uploadResponse.getUrl(), uploadResponse.getPublic_id());

        response.then().statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_02 - Url is not url should return 400")
    public void update_event_banner_not_url_should_return_400(){
        Response response = eventSteps.updateEventBanner(AuthType.AUTH, event_id, "Not_url", uploadResponse.getPublic_id());

        response.then().statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_03 - Empty url should return 200")
    public void update_event_banner_empty_url_should_return_200(){
        Response response = eventSteps.updateEventBanner(AuthType.AUTH, event_id, "", "");

        response.then().statusCode(200);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_04 - Empty event id should return 400")
    public void update_event_banner_empty_event_id_should_return_400(){
        Response response = eventSteps.updateEventBannerRawPath(AuthType.AUTH, "", uploadResponse.getUrl(), uploadResponse.getPublic_id());

        response.then().statusCode(400);
    }

    @Test
    @Story("Validation")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_05 - Invalid event id should return 400")
    public void update_event_banner_invalid_event_id_should_return_400(){
        Response response = eventSteps.updateEventBannerRawPath(AuthType.AUTH, "abc123", uploadResponse.getUrl(), uploadResponse.getPublic_id());

        response.then().statusCode(400);
    }

    @Test
    @Story("Security")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC_UPDATE_EVENT_BANNER_06 - Not own event should return 404")
    public void update_event_banner_not_own_event_should_return_404(){
        authFlow.createAndLoginUser();

        Response response = eventSteps.updateEventBanner(AuthType.AUTH, event_id, uploadResponse.getUrl(), uploadResponse.getPublic_id());

        response.then().statusCode(404);
    }
}
