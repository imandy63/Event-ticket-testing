package models.upload;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UploadResponse {
    String public_id;
    String url;
}
