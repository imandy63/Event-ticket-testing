package steps;

import clients.AuthClient;
import core.AuthType;
import helper.AllureStepHelper;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import utils.AllureAttachment;
import utils.JsonUtils;

import java.util.LinkedHashMap;
import java.util.Map;

public class AuthSteps {

    AuthClient authClient = new AuthClient();

//    Helper function for auth only
    private String mask(String token){
        if(token == null) return null;

        return token.length() <= 20
                ? token
                : token.substring(0, 20) + "...";
    }

    @Step("Login with email: {email}")
    public Response signIn(String email, String password){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("user_email", email);
        request.put("user_password", password);

        return AllureStepHelper.execute(
                request,
                () -> authClient.signIn(email, password)
        );

    }

    @Step("Signup with email: {email}")
    public Response signUp(String email, boolean testFlag){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("verify_key", email);
        request.put("test_flag", testFlag);

        return AllureStepHelper.execute(
                request,
                () -> authClient.signUp(email, testFlag)
        );
    }

    @Step("Verify otp for email: {email}")
    public Response verifyOtp(String email, String otp){
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("verify_key", email);
        request.put("verify_code", otp);

        return AllureStepHelper.execute(
                request,
                () -> authClient.verifyOtp(email, otp)
        );

    }

    @Step("Update password after signup")
    public Response setPasswordAfterSignup(String token, String password){
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("token", token);
        request.put("password", password);

        return AllureStepHelper.execute(
                request,
                () -> authClient.updatePasswordSignUp(token, password)
        );
    }

    @Step("Reset password with email: {email}, testFlag: {testFlag}")
    public Response resetPassword(String email, boolean testFlag){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("user_email", email);
        request.put("test_flag", testFlag);

        return AllureStepHelper.execute(
                request,
                () -> authClient.resetPassword(email, testFlag)
        );
    }

    @Step("Update password reset with token: {token}, password: {password}")
    public Response resetPasswordWithToken(String token, String password){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("token", token);
        request.put("password", password);

        return AllureStepHelper.execute(
                request,
                () -> authClient.updatePasswordReset(token, password)
        );
    }

    @Step("Update password with auth state: {authType}")
    public Response changePassword(AuthType authType,String oldPassword, String newPassword){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("old_password", oldPassword);
        request.put("new_password", newPassword);

        return AllureStepHelper.execute(
                request,
                () -> authClient.updatePassword(authType, oldPassword, newPassword)
        );
    }

    @Step("Refresh token")
    public Response refreshToken(String refreshToken) {
        Map<String, Object> request = new LinkedHashMap<>();

        request.put("refresh_token", refreshToken);

        return AllureStepHelper.execute(
                request,
                () -> authClient.refreshToken(refreshToken)
        );
    }

    @Step("Log out with auth state: {authType}")
    public Response logout(AuthType authType){

        Map<String, Object> request = new LinkedHashMap<>();
        
        request.put("auth_type", authType.name());

        return AllureStepHelper.execute(
                request,
                () -> authClient.logout(authType)
        );
    }

    @Step("Validate token")
    public Response validate(String accessToken, String clientId){

        Map<String, Object> request = new LinkedHashMap<>();

        request.put("token", mask(accessToken));
        request.put("client_id", clientId);

        return AllureStepHelper.execute(
                request,
                () -> authClient.validateToken(
                        accessToken,
                        clientId
                )
        );
    }

    @Step("Get user role with auth state: {authType}")
    public Response getRole(AuthType authType){
        Map<String, Object> request = Map.of(
                "auth_type", authType.name()
        );

        return AllureStepHelper.execute(
                request,
                () -> authClient.getRole(authType)
        );
    }
}
