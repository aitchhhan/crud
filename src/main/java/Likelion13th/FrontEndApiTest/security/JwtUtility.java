package Likelion13th.FrontEndApiTest.security;

import Likelion13th.FrontEndApiTest.exception.HandleJwtException;
import Likelion13th.FrontEndApiTest.exception.InvalidJwtException;
import Likelion13th.FrontEndApiTest.exception.InvalidJwtWithMessageException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtility {
    private final SecretKey secretKey; // JWT 서명에 사용되는 비밀 키 // 생성한 비밀 키의 타입이 SecretKey 타입

    private static final long expirationTime = 1000 * 60 * 60; // 밀리초 단위 // JWT 만료 시간: 1시간

    // JWT 서명에 사용되는 비밀 키 생성
    public JwtUtility(@Value("${jwt.base64Secret}") String base64Secret) { // @Value을 통해 application.yml에서 값 주입
        byte[] decodedKey = Base64.getDecoder().decode(base64Secret); // Base64로 인코딩된 문자열을 디코딩하여 바이트 배열로 변환
        this.secretKey = Keys.hmacShaKeyFor(decodedKey); // Keys.hmacShaKeyFor()는 JWT 서명을 위한 SecretKey 타입 비밀 키 객체를 반환
    }

    // JWT 생성
    public String generateToken(String userId) {
        return Jwts.builder()
                .setSubject(userId) // JWT의 주체로 userId 설정
                .setIssuedAt(new Date()) // JWT 생성 시점 설정
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime)) // JWT 만료 시간 설정
                .signWith(secretKey, SignatureAlgorithm.HS512) // 비밀 키로 서명 // 알아서 HS512 알고리즘을 사용하지만 명확하게 지정하는 것이 좋음
                .compact(); // JWT 생성 후 문자열로 반환
    }

    // JWT 유효성 검사
    public Claims validateToken(String bearerToken) {
        // 1. Bearer 검증
        try {
            if (bearerToken == null || !bearerToken.startsWith("Bearer ")) {
                throw new InvalidJwtException();
            }

            String token = bearerToken.substring(7).trim(); // Bearer 제거
            // 토큰 서명 및 유효성 검증
            Jws<Claims> claimsJws = Jwts.parserBuilder()
                    .setSigningKey(secretKey) // 서명 키 설정
                    .build()
                    .parseClaimsJws(token); // 서명이 유효하지 않거나 변조되었으면 예외 발생
            return claimsJws.getBody(); // 검증된 Claims 반환
        } catch (ExpiredJwtException e) {
            throw new HandleJwtException("만료된 JWT");
        } catch (UnsupportedJwtException e) {
            throw new HandleJwtException("지원되지 않는 JWT 형식");
        } catch (MalformedJwtException e) {
            throw new HandleJwtException("손상된 JWT");
        } catch (SecurityException e) {
            throw new HandleJwtException("서명이 올바르지 않은 JWT");
        } catch (IllegalArgumentException e) {
            throw new HandleJwtException("JWT가 null이거나 빈 문자열임");
        } catch (JwtException e) {
            throw new HandleJwtException("기타 JWT관련 예외");
        }
    }

    // 토큰에서 클레임 추출
//    public Claims getClaimsFromToken(String token) {
//        return Jwts.parserBuilder() // 이러한 형태는 JWT에서 클레임을 추출하는 표준적인 방식
//                .setSigningKey(key) // jwt 서명을 검증하기 위해 필요한 비밀 키 설정, jwt를 생성하며 서명할 때 사용했던 키와 동일해야 함
//                .build() // 설정된 파서를 실제로 사용할 수 있는 파서 객체로 만듬
//                .parseClaimsJws(token) // jwt 토큰 파싱하고, 서명의 유효성 검증
//                .getBody(); // 파싱된 jwt의 Payload에서 Claim 추출
//    }
}
