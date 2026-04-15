package com.felgoriz.restaurantfinder.infrastructure.config;

import com.felgoriz.restaurantfinder.application.port.out.security.TokenGenerator;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Objects;

@AllArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

  private static final String AUTHORIZATION_HEADER_NAME = "Authorization";
  private static final String BEARER_TOKEN_PREFIX = "Bearer ";

  private final TokenGenerator tokenGenerator;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                  FilterChain filterChain) throws ServletException, IOException {
    try {
      String authorizationHeader = request.getHeader(AUTHORIZATION_HEADER_NAME);
      if (Objects.isNull(authorizationHeader) || !authorizationHeader.startsWith(BEARER_TOKEN_PREFIX)) {
        filterChain.doFilter(request, response);
        return;
      }
      String accessToken = authorizationHeader.substring(BEARER_TOKEN_PREFIX.length());
      UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
          tokenGenerator.getSubject(accessToken), null, Collections.emptyList());
      auth.setDetails(accessToken);
      SecurityContextHolder.getContext().setAuthentication(auth);
    } catch (Exception e) {
      sendError(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
      return;
    }
    filterChain.doFilter(request, response);
  }

  private void sendError(HttpServletResponse response, int status, String message) throws IOException {
    response.setContentType("application/json");
    response.setStatus(status);
    response.getWriter().write("{\"error\":\"" + message + "\"}");
  }

}
