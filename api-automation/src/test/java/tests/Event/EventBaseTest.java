package tests.Event;

import io.qameta.allure.Epic;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class EventBaseTest {
    static final String testOtp = "123456";
    static final String validClientId = "event-ticket";

    static final String testEmail = "test@gmail.com";
    static final String validPassword = "Abc@1234";
}
