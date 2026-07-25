package barbearia.com.barbearia.auth;

public record RegisterDTO(
        String name,
        String email,
        String password,
        String phone
) {
}
