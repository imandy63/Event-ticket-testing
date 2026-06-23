package clients;

import core.ApiRoutes;
import core.AuthType;
import io.restassured.response.Response;

public class UserClient extends BaseClient{
    public UserClient(){
        this.BASE_URI= String.format("%s/user", ApiRoutes.IDENTITY_SERVICE);
    }

    public Response getSelf(AuthType authType){
        return jsonRequest(authType)
                .when()
                .get("/self");
    }

    public Response uploadSelf(AuthType authType, String name, Integer gender, String phoneNumber, String dateOfBirth){
        return jsonRequest(authType)
                .body(buildBody(
                        "name", name,
                        "gender", gender,
                        "phone_number", phoneNumber,
                        "date_of_birth", dateOfBirth))
                .when()
                .put("/self");
    }
}
