package models.session.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {

    @JsonProperty("ticket_id")
    private Long ticket_id;

    @JsonProperty("type_name")
    private String type_name;

    @JsonProperty("price")
    private String price;

    @JsonProperty("description")
    private String description;

    @JsonProperty("ticket_sales_start")
    private String ticket_sales_start;

    @JsonProperty("ticket_sales_end")
    private String ticket_sales_end;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("max_quantity")
    private Integer max_quantity;

    @JsonProperty("available_quantity")
    private Integer available_quantity;

    @JsonProperty("max_per_order")
    private Integer max_per_order;

    @JsonProperty("status")
    private Integer status;

    @JsonProperty("created_at")
    private String created_at;

    @JsonProperty("updated_at")
    private String updated_at;
}