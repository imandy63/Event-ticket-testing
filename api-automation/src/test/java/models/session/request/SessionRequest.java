package models.session.request;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SessionRequest {

    private Long session_id;

    private String start;

    private String end;

    private List<TicketRequest> tickets;
}