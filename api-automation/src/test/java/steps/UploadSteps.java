package steps;

import clients.UploadClient;
import core.AuthType;
import helper.AllureStepHelper;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class UploadSteps {

    private UploadClient uploadClient = new UploadClient();

    @Step("Upload file with auth type: {authType}")
    public Response uploadFile(AuthType authType, File file){
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("file_name", file.getName());
        request.put("file_size_bytes", file.length());
        request.put("file_extension",
                file.getName().contains(".")
                        ? file.getName().substring(
                        file.getName().lastIndexOf(".") + 1
                )
                        : "unknown"
        );

        return AllureStepHelper.execute(
                request,
                () -> uploadClient.uploadImage(
                        authType,
                        file
                )
        );
    }
}
