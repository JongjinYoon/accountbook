package com.account.accountbook.service.common;


import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import jakarta.xml.bind.DatatypeConverter;

@Service("jwtService")
public class JwtService {
    private String secretKey = "axcvlgk,%#%12seff@!lmiosd)9*&^&&Hbhybh!$#%SASFxxfasxcvd@gergfhfdnth##%#we3546@#$#@@!x3";

    public String getToken(String key, Object value) {

        Date expTime = new Date();
        expTime.setTime(expTime.getTime() + 1000 * 60 * 5); // 토큰 만료 시간 5분
        byte[] secretByteKey = DatatypeConverter.parseBase64Binary(secretKey);
        Key signKey = new SecretKeySpec(secretByteKey, SignatureAlgorithm.HS256.getJcaName());

        Map<String, Object> headerMap = new HashMap<>();
        headerMap.put("typ", "JWT");
        headerMap.put("alg", "HS256");

        Map<String, Object> map = new HashMap<>();
        map.put(key, value);

        JwtBuilder builder = Jwts.builder().setHeader(headerMap)
                        .setClaims(map)
                        .setExpiration(expTime)
                        .signWith(signKey, SignatureAlgorithm.HS256);

        return builder.compact();
    }

    public Claims getClaims(String token) {
        if(token != null && token != "") {
            try {
                byte[] secretByteKey = DatatypeConverter.parseBase64Binary(secretKey);
                Key signKey = new SecretKeySpec(secretByteKey, SignatureAlgorithm.HS256.getJcaName());
                Claims claims = Jwts.parserBuilder().setSigningKey(signKey).build().parseClaimsJws(token).getBody();
                return claims;
            } catch (ExpiredJwtException e) {
                // 만료
            } catch (JwtException e) {
                //유효하지 않음
            }
        }
        return null;
    }

    public boolean isValid(String token) {
        return this.getClaims(token) != null;
    }

    public int getId(String token) {
        Claims claims = this.getClaims(token);

        if (claims != null) {
            return Integer.parseInt(claims.get("id").toString());
        }

        return 0;
    }
    
}
