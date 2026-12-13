package br.com.gbrlo.roomsbook.security.infrastructure.filter;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.repository.AuthenticationUserRepository;
import br.com.gbrlo.roomsbook.security.infrastructure.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final AuthenticationUserRepository authenticationUserRepository;

    public JwtAuthenticationFilter(JwtService jwtService,
                                   AuthenticationUserRepository authenticationUserRepository) {
        this.jwtService = jwtService;
        this.authenticationUserRepository = authenticationUserRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        var token = extractToken(request);
        var isValidToken = jwtService.verify(token);

        if (!isValidToken) {
            filterChain.doFilter(request, response);
            return;
        }

        var email = obtainEmail(token);

        authenticationUserRepository.findByEmail(email)
                .ifPresent(authenticationUser ->
                        SecurityContextHolder.getContext().setAuthentication(authenticationFrom(authenticationUser))
                );

        filterChain.doFilter(request, response);
    }

    private Authentication authenticationFrom(AuthenticationUser authenticationUser) {
        return new UsernamePasswordAuthenticationToken(authenticationUser.getEmail(), null, List.of());
    }

    private String obtainEmail(String token) {
        var claims = jwtService.getClaims(token);
        return claims == null ? null : claims.getSubject();
    }

    private String extractToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        return authorizationHeader == null ? null : authorizationHeader.split(" ")[1];
    }
}
