package core;

import models.auth.TokenPair;

public class TokenManager {
    private static final ThreadLocal<TokenPair> tokenHolder = new ThreadLocal<>();

    public static void setToken(TokenPair tokenPair){
        tokenHolder.set(tokenPair);
    }

    public static String getAccessToken() {
        return tokenHolder.get().getAccessToken();
    }

    public static String getRefreshToken() {
        return tokenHolder.get().getRefreshToken();
    }

    public static TokenPair getTokenPair() {return tokenHolder.get(); }

    public static void clear() {
        tokenHolder.remove();
    }
}
