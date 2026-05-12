package com.example.Login.auth.api.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.Login.auth.api.model.User.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {
    //Terceirização da chave de acesso ao banco de dados
    @Value("${api.security.token.secret}")
    private String secret;

    private static final String ISSUER = "login-auth-api";

    //criação do token
    public String generateToken(User user) {
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);

            String token = JWT.create().withIssuer(ISSUER)
                    .withSubject(user.getEmail())
                    .withExpiresAt(this.generateExpirationDate())
                    .sign(algorithm);
            return token;
        }catch(JWTCreationException exception){
            throw new RuntimeException("Error while authenticating");
        }
    }

    //Data de expiração do token (2 horas apos gerado)
    private Instant generateExpirationDate() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.UTC);
    }

    //Validação de token

    public String tokenValidation(String token){
        if (token == null || token.isBlank()) return null;
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getSubject();
        }catch(JWTVerificationException exception){
            return null;
        }
    }
}
