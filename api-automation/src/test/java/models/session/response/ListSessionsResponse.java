package models.session.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListSessionsResponse {
    @JsonProperty("event_id")
    private Integer event_id;

    @JsonProperty("sessions")
    private List<SessionResponse> sessions;
}
