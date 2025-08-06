package com.example.e_trade_system.config;

import com.example.e_trade_system.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest sorğu,
                                    HttpServletResponse cavab,
                                    FilterChain filterZənciri) throws ServletException, IOException {

        try {
            String jwt = sorğudanJwtAl(sorğu);

            if (StringUtils.hasText(jwt) && jwtUtil.validateToken(jwt) &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                String istifadəçiAdı = jwtUtil.getUsernameFromToken(jwt);

                UserDetails istifadəçiDetalları = userDetailsService.loadUserByUsername(istifadəçiAdı);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                istifadəçiDetalları,
                                null,
                                istifadəçiDetalları.getAuthorities()
                        );

                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(sorğu));

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception ex) {
            logger.error("İstifadəçinin autentifikasiyası qurula bilmədi", ex);
        }

        filterZənciri.doFilter(sorğu, cavab);
    }

    private String sorğudanJwtAl(HttpServletRequest sorğu) {
        String bearerToken = sorğu.getHeader("Authorization");

        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        return null;
    }
}