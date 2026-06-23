package steps;

import clients.UserClient;
import core.AuthType;
import helper.AllureStepHelper;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.LinkedHashMap;
import java.util.Map;

public class UserSteps {
    private final UserClient userClient = new UserClient();

    @Step("Update self with auth state: {authType}")
    public Response getSelf(AuthType authType){

        return AllureStepHelper.execute(
                Map.of("auth_type", authType.name()),
                () -> userClient.getSelf(authType)
        );
    }

    @Step("Update self info with auth state: {authType}, info: {name}, {gender}, {phoneNumber}, {dateOfBirth}")
    public Response updateSelf(AuthType authType, String name, Integer gender, String phoneNumber, String dateOfBirth){
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("name", name);
        request.put("gender", gender);
        request.put("phone_number", phoneNumber);
        request.put("date_of_birth", dateOfBirth);

        return AllureStepHelper.execute(
                request,
                () -> userClient.uploadSelf(
                        authType,
                        name,
                        gender,
                        phoneNumber,
                        dateOfBirth
                )
        );
    }
}
