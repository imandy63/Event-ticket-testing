package helper;

import io.restassured.response.Response;
import utils.AllureAttachment;
import utils.JsonUtils;

import java.util.function.Supplier;

public class AllureStepHelper {

    public static Response execute(
            Object request,
            Supplier<Response> action
    ) {

        AllureAttachment.attachJson(
                "Request",
                JsonUtils.toJson(request)
        );

        Response response = action.get();

        AllureAttachment.attachJson(
                "Response",
                response.asPrettyString()
        );

        return response;
    }
}
