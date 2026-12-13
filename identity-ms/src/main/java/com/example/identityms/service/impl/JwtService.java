package com.example.identityms.service.impl;

import com.example.identityms.service.IJwtService;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.RSAKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.io.Decoders;

import javax.crypto.SecretKey;
import java.math.BigInteger;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.*;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class JwtService implements IJwtService {
    @Value("${spring.jwt.access-expiration}")
    private long jwtExpiration;
    private final RSAKey rsaKey;
    private PrivateKey privateKey;
    private PublicKey publicKey;

    @PostConstruct
    public void init() throws JOSEException {
        this.privateKey = rsaKey.toRSAPrivateKey();
        this.publicKey = rsaKey.toRSAPublicKey();
    }



    @Override
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(a ->a.replace("ROLE_", ""))
                .toList()
        );
        return generateToken(claims,  userDetails);
    }

    public String generateToken(Map<String, Object> claims, UserDetails userDetails) {
        return buildToken(claims, userDetails,jwtExpiration);
    }

    @Override
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = userDetails.getUsername();
        return extractUsername(token).equals(username) & !isTokenExpired(token);
    }

    @Override
    public ResponseCookie generateJwtCookie(String jwt) {
        return null;
    }

    @Override
    public String getJwtFromCookies(HttpServletRequest request) {
        return "";
    }

    @Override
    public ResponseCookie getCleanJwtCookie() {
        return null;
    }




    public String buildToken(Map<String, Object> claims, UserDetails userDetails, long expiration) {
        return
                Jwts.builder()
                        .header().keyId("key-1").and()
                        .claims(claims)
                        .signWith(privateKey, Jwts.SIG.RS256)
                        .subject(userDetails.getUsername())
                        .issuedAt(new Date(System.currentTimeMillis()))
                        .expiration(new Date(System.currentTimeMillis() + expiration))
                        .compact();
    }


    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolvers) {
        final Claims claims = extractAllClaims(token);
        return claimsResolvers.apply(claims);
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Map<String, Object> jwks() {
        RSAPublicKey pub = (RSAPublicKey) publicKey;
        Base64.Encoder enc = Base64.getUrlEncoder().withoutPadding();
        return Map.of("keys", List.of(Map.of(
                "kty", "RSA", "alg", "RS256", "use", "sig", "kid", "key-1",
                "n", enc.encodeToString(unsigned(pub.getModulus())),
                "e", enc.encodeToString(unsigned(pub.getPublicExponent())))));
    }

    private static byte[] unsigned(BigInteger v) {
        byte[] b = v.toByteArray();
        return (b[0] == 0) ? Arrays.copyOfRange(b, 1, b.length) : b;   // drop the sign byte
    }
}
