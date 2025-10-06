package com.example.edu_tech.bo;
import com.example.edu_tech.port.UserPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.*;
import java.util.function.Function;

@Component
public class JWTBO {


    String secretKey = "Z3Vlc3RfdGhpc19zaG91bGRiZXJlMzJieXRlc19sb25n";
    public String generateJWTToken(UserPrincipal users){

        Date now = new Date();
        Date expiry = new Date(now.getTime() + 60 * 60 * 1000);
        Map<String, Object>userRoleClaim=new HashMap<>();


          // userRoleClaim.put("UserName",users.getUserName());
           userRoleClaim.put("UserRole",users.getAuthorities());

          // Long subjects=users.getUserId();


      return   Jwts.builder()
                .setClaims(userRoleClaim)
                .setSubject(users.getEmailId())
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(generateKey())
                .compact();
    }


    private SecretKey generateKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public boolean isTokenValid(String token, UserPrincipal userPrincipal){
        String userEmail=extractClaims1(token).getSubject();
        return userEmail.equals(userPrincipal.getEmailId()) && !isTokenExpired(token);
    }

    public boolean isTokenExpired(String token){
        //  extractClaims(token,Claims::getExpiration);
        return extractClaims1(token).getExpiration().before(new Date());
    }

    public String extractEmail(String token) {
      return   extractClaims(token,Claims::getSubject);
    }

    public <T> T extractClaims(String token, Function<Claims,T> getClaims){
        Claims claims=extractClaims1(token);
       return getClaims.apply(claims);
    }

    public Claims extractClaims1(String token){
      return   Jwts.parserBuilder()
                .setSigningKey(generateKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }



//    purpose of parserBuilder
//    Reading the JWT token string
//    Verifying its signature using a key
//    Extracting the claims (like username, roles, expiration)

//    setsigningkey for verify signature


 //parseClaimsJws(token) to validate and extract claims.

}





//public String generateRefreshToken(UserPrincipal userPrincipal){
//
//    Date date=new Date();
//    Date expiry=new Date(date.getTime()+ 1000 * 1000 * 1000);
//    Map<String,Object>userRoleClaim=new HashMap<>();
//    userRoleClaim.put("UserRole",userPrincipal.getAuthorities());
//    return   Jwts.builder()
//            .setClaims(userRoleClaim)
//            .setSubject(userPrincipal.getEmailId())
//            .setIssuedAt(date)
//            .setExpiration(expiry)
//            .signWith(generateKey())
//            .compact();
//}
//