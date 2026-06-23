package tests.Auth;
import io.qameta.allure.Epic;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.*;
import tests.BaseTest;

public class AuthBaseTest extends BaseTest {

    String testOtp = "123456";
    String validPassword = "Abc@1234";
    String validClientId = "event-ticket";
}
