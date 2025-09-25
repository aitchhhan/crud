package Likelion13th.FrontEndApiTest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class InvalidJwtWithMessageException extends RuntimeException  {
    public InvalidJwtWithMessageException(String message) {
        super(message);
    }
}
