package models.session.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TicketRequest {

    private Long ticket_id;

    private String type_name;

    private Double price;

    private Integer max_quantity;

    private String description;

    private String currency;

    private Integer max_per_order;

    private String ticket_sales_start;

    private String ticket_sales_end;
}