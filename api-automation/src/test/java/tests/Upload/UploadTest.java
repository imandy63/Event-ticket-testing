package tests.Upload;

import core.AuthType;
import flows.AuthFlow;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.UploadSteps;
import tests.BaseTest;

import java.io.File;

@Epic("UPLOAD Service")
@Feature("Upload")
public class UploadTest extends BaseTest {
    private static final AuthFlow authFlow = new AuthFlow();

    private final UploadSteps uploadSteps = new UploadSteps();

    @BeforeAll
    public static void setup(){
        authFlow.createAndLoginUser();
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive")
    @DisplayName("TC_UPLOAD_01 - Valid upload should return 200 + image_url & image_public_id")
    public void upload_valid_should_return_200_and_upload_info(){
        File file = new File("src/test/resources/files/image.jpg");

        Response response = uploadSteps.uploadFile(AuthType.AUTH,file);

        response.then()
                .statusCode(200);
        Assertions.assertNotNull(response.jsonPath().get("data"));

        Assertions.assertNotNull(response.jsonPath().get("data.url"));
        Assertions.assertNotNull(response.jsonPath().get("data.public_id"));
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Business logic")
    @DisplayName("TC_UPLOAD_02 - Not image file should return 400")
    public void upload_with_not_image_file(){
        File file = new File("src/test/resources/files/text.txt");

        uploadSteps.uploadFile(AuthType.AUTH,file)
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Business logic")
    @DisplayName("TC_UPLOAD_03 - Image file too large should return 400")
    public void upload_with_large_image_file(){
        File file = new File("src/test/resources/files/image510mb.jpg");

        uploadSteps.uploadFile(AuthType.AUTH,file)
                .then()
                .statusCode(400);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Security")
    @DisplayName("TC_UPLOAD_04 - Unauthorized upload should return 401")
    public void upload_with_unauthorized_upload_should_return_401(){
        File file = new File("src/test/resources/files/image.jpg");

        uploadSteps.uploadFile(AuthType.NO_AUTH,file)
                .then()
                .statusCode(401);
    }
}
