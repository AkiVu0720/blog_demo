package akivu.blogchat.unit;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;

@Component
public class JWTHelper {
    @Value("${jwt.secret.key}")
    private String secretKey;
    public String generateToken(String username) {
        Key key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
        String jws = Jwts.builder() // (1)
                .subject(username)         // (2)
                .signWith(key)          // (3) <---
                .compact();// (4)
        return jws;
    }
    public Claims decodeToken(String token) {
        Claims claims = Jwts.parser().setSigningKey(secretKey)
                .build()
                .parseSignedClaims(token).getPayload();
        return claims;
    }
}
