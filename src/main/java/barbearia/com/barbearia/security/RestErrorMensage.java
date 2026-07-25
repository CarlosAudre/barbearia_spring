package barbearia.com.barbearia.security;

import org.springframework.http.HttpStatus;

public class RestErrorMensage{
    private HttpStatus status;
    private String message;

    public RestErrorMensage(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
