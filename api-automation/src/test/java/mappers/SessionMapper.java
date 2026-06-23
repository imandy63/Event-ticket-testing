package mappers;

import models.session.request.ListSessionsRequest;
import models.session.request.SessionRequest;
import models.session.request.TicketRequest;
import models.session.response.ListSessionsResponse;
import models.session.response.SessionResponse;
import models.session.response.TicketResponse;

import java.util.List;
import java.util.stream.Collectors;

public class SessionMapper {

    public static ListSessionsRequest toUpdateRequest(
            ListSessionsResponse response
    ) {

        List<SessionRequest> sessions =
                response.getSessions()
                        .stream()
                        .map(SessionMapper::mapSession)
                        .collect(Collectors.toList());

        return ListSessionsRequest.builder()
                .sessions(sessions)
                .build();
    }

    private static SessionRequest mapSession(
            SessionResponse session
    ) {

        return SessionRequest.builder()
                .session_id(session.getSession_id())
                .start(session.getStart())
                .end(session.getEnd())
                .tickets(
                        session.getTickets()
                                .stream()
                                .map(SessionMapper::mapTicket)
                                .collect(Collectors.toList())
                )
                .build();
    }

    private static TicketRequest mapTicket(
            TicketResponse ticket
    ) {

        return TicketRequest.builder()
                .ticket_id(ticket.getTicket_id())
                .type_name(ticket.getType_name())
                .price(Double.parseDouble(ticket.getPrice()))
                .description(ticket.getDescription())
                .currency(ticket.getCurrency())
                .max_quantity(ticket.getMax_quantity())
                .max_per_order(ticket.getMax_per_order())
                .ticket_sales_start(ticket.getTicket_sales_start())
                .ticket_sales_end(ticket.getTicket_sales_end())
                .build();
    }
}
