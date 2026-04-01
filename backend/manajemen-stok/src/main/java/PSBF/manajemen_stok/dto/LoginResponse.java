package PSBF.manajemen_stok.dto;

public class LoginResponse {

    private final String token;
    private final String tokenType;
    private final long expiresIn;
    private final UserProfileResponse user;

    public LoginResponse(String token, String tokenType, long expiresIn, UserProfileResponse user) {
        this.token = token;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public UserProfileResponse getUser() {
        return user;
    }
}
