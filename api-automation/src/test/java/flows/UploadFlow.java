package flows;

import clients.UploadClient;
import core.AuthType;
import io.restassured.response.Response;
import models.upload.UploadResponse;

import java.io.File;

public class UploadFlow {

    private final AuthFlow authFlow = new AuthFlow();
    private final UploadClient uploadClient = new UploadClient();

    public UploadResponse uploadImageGetUrlAndPublicId(AuthType authType){
        File file = new File("src/test/resources/files/image.jpg");

        Response response = uploadClient.uploadImageWithoutAllure(authType, file);

        String url = response.jsonPath().getString("data.url");
        String publicId = response.jsonPath().getString("data.public_id");

        UploadResponse uploadResponse = UploadResponse.builder().build();

        uploadResponse.setUrl(url);
        uploadResponse.setPublic_id(publicId);

        return uploadResponse;
    }
}
