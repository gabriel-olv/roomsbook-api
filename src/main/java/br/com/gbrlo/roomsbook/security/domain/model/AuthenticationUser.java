package br.com.gbrlo.roomsbook.security.domain.model;

public class AuthenticationUser {

    private Long userId;
    private String email;
    private String password;

    public AuthenticationUser(Long userId, String email, String password) {
        this.userId = userId;
        this.email = email;
        this.password = password;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
