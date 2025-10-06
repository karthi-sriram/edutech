package com.example.edu_tech.configuration;
import com.example.edu_tech.bo.JWTBO;
import com.example.edu_tech.bo.UserDetailBO;
import com.example.edu_tech.port.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Configuration
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    JWTBO jwtbo;

    @Autowired
    UserDetailBO userDetail;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

      String auth=request.getHeader("Authorization");
      if(auth==null||!auth.startsWith("Bearer")){
          filterChain.doFilter(request,response);
          return;
      }


        String jwt = auth.substring(7);
        String userEmail = jwtbo.extractEmail(jwt);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (userEmail != null && authentication == null) {
            UserDetails userDetails = userDetail.loadUserByUsername(userEmail);
            if (jwtbo.isTokenValid(jwt, (UserPrincipal) userDetails)) {
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }

        }

        filterChain.doFilter(request,response);
    }

}
//--------------------------------------------------------------------------------------------------------------------------------------