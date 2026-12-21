package cristinacorbetta.ncc_booking.tools;

import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.exceptions.UnauthorizedException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTTools {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String createToken(User user) {
        return Jwts.builder()
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7))
                .subject(String.valueOf(user.getId()))
                .signWith(getKey())
                .compact();
    }

    public void verifyToken(String token) {
        try {
            Jwts.parser().verifyWith(getKey()).build().parse(token);
        } catch (Exception ex) {
            throw new UnauthorizedException("Invalid or expired token, please log in again");
        }
    }

    public String extractIdFromToken(String token) {
        return Jwts.parser().verifyWith(getKey()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}