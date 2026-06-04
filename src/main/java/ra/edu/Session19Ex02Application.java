package ra.edu;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ra.edu.security.jwt.InsecureTokenService;

import java.security.Key;
import java.util.Date;

@SpringBootApplication
public class Session19Ex02Application {

    public static void main(String[] args) throws Exception {

        System.out.println("========== INSECURE SYSTEM ==========");

        InsecureTokenService insecure = new InsecureTokenService();

        String token = insecure.generateToken("user1");

        System.out.println("TOKEN: " + token);
        System.out.println("VALID: " + insecure.validateToken(token));

        System.out.println("\n--- ATTACKER FAKE TOKEN ---");

        // ✅ FIX KEY LENGTH (>= 32 bytes)
        Key fakeKey = Keys.hmacShaKeyFor(
                "FakeKey123456789012345678901234567890".getBytes()
        );

        String fakeToken = Jwts.builder()
                .setSubject("admin")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000000))
                .signWith(fakeKey, SignatureAlgorithm.HS256)
                .compact();

        System.out.println("FAKE TOKEN VALID: " + insecure.validateToken(fakeToken));
    }
}