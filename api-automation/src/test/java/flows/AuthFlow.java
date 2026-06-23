package flows;

import clients.AuthClient;
import core.TokenManager;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import models.auth.TokenPair;
import models.common.ApiResponse;
import utils.TestDataGenerator;

public class AuthFlow {

    private static final String DEFAULT_PASSWORD = "Abc@1234";
    private static final String TEST_OTP = "123456"; // only works if test_flag is true

    private final AuthClient authClient = new AuthClient();

    public TokenPair completeSignup(String email, String password) {
        authClient.signUpWithoutAllure(email, true)
                .then().statusCode(200);

        Response verifyRes = authClient.verifyOtpWithoutAllure(email, TEST_OTP);
        verifyRes.then().statusCode(200);

        String token = verifyRes.jsonPath().getString("data.token");

        authClient.updatePasswordSignUpWithoutAllure(token, password)
                .then().statusCode(200);

        Response loginRes = authClient.signInWithoutAllure(email, password);
        loginRes.then().statusCode(200);

        return unwrapTokenPair(loginRes);
    }

    public TokenPair login(String email, String password) {
        Response res = authClient.signInWithoutAllure(email, password);
        res.then().statusCode(200);

        return unwrapTokenPair(res);
    }

    public String createAndLoginUser() {
        String email = TestDataGenerator.RandomEmail();
        TokenPair token = completeSignup(email, DEFAULT_PASSWORD);

        TokenManager.setToken(token);

        return email;
    }

    private TokenPair unwrapTokenPair (Response response){
        System.out.println(response);
        return response.as(new TypeRef<ApiResponse<TokenPair>>(){}).getData();
    }
}
