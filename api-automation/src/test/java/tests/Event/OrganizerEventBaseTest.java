package tests.Event;

import core.TokenManager;
import flows.AuthFlow;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeAll;

public class OrganizerEventBaseTest extends EventBaseTest{
    private static final String adminEmail = "admin@gmail.com";

    static final AuthFlow authFlow = new AuthFlow();

    @BeforeAll
    public static void setup(){
        TokenPair token = authFlow.login(adminEmail, validPassword);
        TokenManager.setToken(token);
    }
}
