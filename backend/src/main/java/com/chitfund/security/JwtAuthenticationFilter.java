package com.chitfund.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.util.StringUtils;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            String jwt = getJwtFromRequest(request);
            System.out.println("🔍 [JwtAuthenticationFilter] Processing request: " + request.getMethod() + " " + request.getRequestURI());
            System.out.println("🔑 [JwtAuthenticationFilter] JWT token extracted: " + (jwt != null ? jwt.substring(0, 30) + "..." : "NULL"));

            if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
                String email = tokenProvider.getEmailFromJWT(jwt);
                System.out.println("✅ [JwtAuthenticationFilter] Token valid, user email: " + email);
                
                UserDetails userDetails = userDetailsService.loadUserByUsername(email);
                System.out.println("✅ [JwtAuthenticationFilter] User details loaded, authorities: " + userDetails.getAuthorities());

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("✅ [JwtAuthenticationFilter] Authentication set in SecurityContext");
            } else {
                System.out.println("⚠️  [JwtAuthenticationFilter] JWT is empty or invalid");
            }
        } catch (Exception ex) {
            System.out.println("❌ [JwtAuthenticationFilter] Error: " + ex.getMessage());
            logger.error("Could not set user authentication in security context", ex);
        }

        filterChain.doFilter(request, response);
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        System.out.println("🔍 [JwtAuthenticationFilter] Authorization header: " + (bearerToken != null ? bearerToken.substring(0, 30) + "..." : "NULL"));
        
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            System.out.println("✅ [JwtAuthenticationFilter] Bearer token extracted");
            return token;
        }
        System.out.println("⚠️  [JwtAuthenticationFilter] No Bearer token found");
        return null;
    }
}
