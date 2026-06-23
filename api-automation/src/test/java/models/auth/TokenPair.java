package models.auth;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TokenPair {
    @JsonProperty("id")
    private String id;

    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("refresh_token")
    private String refreshToken;

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
