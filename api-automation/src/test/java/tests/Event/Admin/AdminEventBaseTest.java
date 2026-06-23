package tests.Event.Admin;

import core.Account;
import flows.AuthFlow;
import models.auth.TokenPair;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import steps.EventSteps;
import tests.BaseTest;

public class AdminEventBaseTest  extends BaseTest {

    static final AuthFlow authFlow = new AuthFlow();
    static final EventSteps eventSteps = new EventSteps();

    public TokenPair token;

    @BeforeEach
    public void setup(){
        token = authFlow.login(Account.getAdminEmail(), Account.getAdminPassword());
    }
}
