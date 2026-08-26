package rs.it355.kvarovi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

/**
 * Generiše i validira JWT tokene. Tajni ključ i vreme trajanja tokena
 * čitaju se iz application.properties (jwt.secret, jwt.expiration-ms).
 */
@Component
public class JwtUtil {

    private final SecretKey kljuc;
    private final long trajanjeMs;

    public JwtUtil(@Value("${jwt.secret}") String secret,
                    @Value("${jwt.expiration-ms}") long trajanjeMs) {
        this.kljuc = Keys.hmacShaKeyFor(secret.getBytes());
        this.trajanjeMs = trajanjeMs;
    }

    public String generisiToken(UserDetails userDetails) {
        Date sada = new Date();
        Date istice = new Date(sada.getTime() + trajanjeMs);

        String uloga = userDetails.getAuthorities().stream()
                .findFirst()
                .map(Object::toString)
                .orElse("");

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("uloga", uloga)
                .issuedAt(sada)
                .expiration(istice)
                .signWith(kljuc)
                .compact();
    }

    public String izvuciUsername(String token) {
        return izvuciClaim(token, Claims::getSubject);
    }

    public boolean jeTokenValidan(String token, UserDetails userDetails) {
        String username = izvuciUsername(token);
        return username.equals(userDetails.getUsername()) && !jeIstekao(token);
    }

    private boolean jeIstekao(String token) {
        return izvuciClaim(token, Claims::getExpiration).before(new Date());
    }

    private <T> T izvuciClaim(String token, Function<Claims, T> resolver) {
        Claims claims = Jwts.parser().verifyWith(kljuc).build().parseSignedClaims(token).getPayload();
        return resolver.apply(claims);
    }
}
