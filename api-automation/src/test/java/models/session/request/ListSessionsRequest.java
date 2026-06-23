package models.session.request;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ListSessionsRequest {
    private List<SessionRequest> sessions;
}
