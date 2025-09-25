package Likelion13th.FrontEndApiTest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidIdException.class)
    public ResponseEntity<String> invalidId(InvalidIdException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("그 id에 해당하는 멤버가 없습니다.");
    }

    @ExceptionHandler(InvalidUserIdException.class)
    public ResponseEntity<String> invalidUserId(InvalidUserIdException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("그 userId에 해당하는 멤버가 없습니다.");
    }

    @ExceptionHandler(NotEqualsUserIdException.class)
    public ResponseEntity<String> notEqualsUserId(NotEqualsUserIdException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("현재 로그인한 userId와 입력한 userId가 다릅니다.");
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<String> invalidUserId(InvalidPasswordException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("password가 틀렸습니다.");
    }

    @ExceptionHandler(IsPresentUserIdException.class)
    public ResponseEntity<String> isPresenUsertId(IsPresentUserIdException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("그 userId에 해당하는 멤버가 이미 존재합니다.");
    }

    @ExceptionHandler(InvalidJwtException.class)
    public ResponseEntity<String> invalidJwt(InvalidJwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("잘못된 JWT 형식입니다.");
    }

    @ExceptionHandler(InvalidJwtWithMessageException.class)
    public ResponseEntity<String> invalidJwtWithMessage(InvalidJwtWithMessageException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
    }

    @ExceptionHandler(HandleJwtException.class)
    public ResponseEntity<String> handleJwt(HandleJwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
    }

    @ExceptionHandler(EmptyJwtException.class)
    public ResponseEntity<String> emptyJwt(HandleJwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Header에 Jwt가 없습니다.");
    }
}
