package clients;

import core.ApiRoutes;
import core.AuthType;
import io.restassured.response.Response;

import java.io.File;

public class UploadClient extends BaseClient{

    public UploadClient() {
        this.BASE_URI = ApiRoutes.UPLOAD_SERVICE;
    }

    public Response uploadImageWithoutAllure(AuthType authType, File file){
        return formRequest(authType)
                .multiPart("file", file)
                .when()
                .post("/upload");
    }

    public Response uploadImage(AuthType authType, File file){
        return allureFormRequest(authType)
                .multiPart("file", file)
                .when()
                .post("/upload");
    }

}
