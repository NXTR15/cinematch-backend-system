package com.abieldev.cinematch.security;

import com.abieldev.cinematch.entity.UserEntity;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtProvider
{
    // Accessing Config from application.properties
    @Value("${app.jwt.secret}")
    private String jwtSecret;
    @Value("${app.jwt.expiration}")
    private Long jwtAccessTokenExpiration;
    @Value("${app.jwt.issuer}")
    private String jwtIssuer;
    @Value("${app.jwt.refresh_expiration}")
    private Long jwtRefreshTokenExpiration;

    // Generate JWT Token (Claims in Payload)
    public String generateToken(UserEntity userEntity)
    {
        return Jwts.builder()
                // Set Subject (Username)
                .subject(userEntity.getUsername())
                // Set Issuer
                .issuer(jwtIssuer)
                // Set Expiration
                .expiration(new Date(new Date().getTime() + jwtAccessTokenExpiration))
                // Set Claims (Public claim)
                .claim("role", userEntity.getRole().getDisplayName())
                // Set sign in key (Header and Secret Key)
                .signWith(getSignInKey())
                .compact();
    }

    // Validate JWT Token
    public boolean verifyToken(String token)
    {
        try
        {
            Jwts.parser()
                    .verifyWith(getSignInKey())
                    .build()
                    .parseSignedClaims(token);

            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }

    // Secret key -> Signing Key
    private SecretKey getSignInKey()
    {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }
}
