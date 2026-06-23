package factories;

import models.session.request.ListSessionsRequest;
import models.session.request.SessionRequest;
import models.session.request.TicketRequest;
import utils.TestDataGenerator;

import java.util.List;

public class SessionRequestFactory {
    public static ListSessionsRequest validSingleSession() {

        TicketRequest ticket =
                validTicket(10);

        SessionRequest session =
                validSession(List.of(ticket),15);

        return ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();
    }

    public static ListSessionsRequest validMultipleSessions() {

        SessionRequest session1 =
                validSession(List.of(validTicket(10)),15);

        SessionRequest session2 =
                validSession(List.of(validTicket(10)),20);

        return ListSessionsRequest.builder()
                .sessions(List.of(session1, session2))
                .build();
    }

    public static ListSessionsRequest sqlInjectionTicket() {

        TicketRequest ticket =
                validTicket(10);

        ticket.setType_name("' OR 1=1 --");

        SessionRequest session =
                validSession(List.of(ticket),15);

        return ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();
    }

    public static ListSessionsRequest xssTicket() {

        TicketRequest ticket =
                validTicket(30);

        ticket.setDescription("<script>alert(1)</script>");

        SessionRequest session =
                validSession(List.of(ticket),15);

        return ListSessionsRequest.builder()
                .sessions(List.of(session))
                .build();
    }

    public static TicketRequest validTicket(int dateDiff) {

        return TicketRequest.builder()
                .type_name(TestDataGenerator.RandomTicketName())
                .price(100.0)
                .max_quantity(100)
                .description(TestDataGenerator.RandomDescription())
                .currency("VND")
                .ticket_sales_start(TestDataGenerator.GetDateTimeString(10,0))
                .ticket_sales_end(TestDataGenerator.GetDateTimeString(10, 1))
                .max_per_order(2)
                .build();
    }

    public static SessionRequest validSession(
            List<TicketRequest> tickets,
            int dateDiff
    ) {

        return SessionRequest.builder()
                .start(TestDataGenerator.GetDateTimeString(dateDiff,0))
                .end(TestDataGenerator.GetDateTimeString(dateDiff,1))
                .tickets(tickets)
                .build();
    }
}