package tests.User;

import flows.AuthFlow;
import io.qameta.allure.Epic;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import tests.BaseTest;

public class UserBaseTest extends BaseTest {

    public final static AuthFlow authFlow = new AuthFlow();

}
