package com.restaurant.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
   private final JwtAuthenticationFilter jwtAuthenticationFilter;
   private final UserDetailsService userDetailsService;
   private final PasswordEncoder passwordEncoder;
   public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                         UserDetailsService userDetailsService,
                         PasswordEncoder passwordEncoder) {
       this.jwtAuthenticationFilter = jwtAuthenticationFilter;
       this.userDetailsService = userDetailsService;
       this.passwordEncoder = passwordEncoder;
   }
   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
      http
          .csrf(csrf -> csrf.disable())
          .sessionManagement(session ->
              session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
          )
          .authorizeHttpRequests(auth -> auth
              // AUTH
              .requestMatchers("/api/auth/**").permitAll()
              .requestMatchers(
            		   "/api/auth/forgot-password",
            		   "/api/auth/reset-password"
            		).permitAll()
              // USER APIs
              .requestMatchers("/api/users/me").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
              .requestMatchers("/api/users/**").hasAuthority("ROLE_ADMIN")
              .requestMatchers("/api/users/role/**").hasAuthority("ROLE_ADMIN")
              // BOOKINGS
              .requestMatchers(HttpMethod.POST, "/api/bookings").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
              .requestMatchers(HttpMethod.GET, "/api/bookings/my").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
              .requestMatchers("/api/bookings/**").hasAuthority("ROLE_ADMIN")
              // RESTAURANT TABLE APIs
              .requestMatchers(HttpMethod.GET, "api/tables","api/tables/","api/tables/*","/api/tables/**")
              .hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
              // ANY OTHER REQUEST
              .requestMatchers(HttpMethod.PUT, "/api/foods/**")
              .hasAuthority("ROLE_ADMIN")
              
              .requestMatchers(HttpMethod.GET, "/api/foods/**")
              .hasAnyAuthority("ROLE_ADMIN","ROLE_USER")
              
           // REVIEWS
              .requestMatchers(HttpMethod.POST, "/api/reviews").hasAuthority("ROLE_USER")
              .requestMatchers(HttpMethod.GET, "/api/reviews/**").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
              .requestMatchers(HttpMethod.DELETE, "/api/reviews/**").hasAuthority("ROLE_ADMIN")
              
              .requestMatchers(
            		   "/api/auth/validate-token",
            		   "/api/auth/refresh-token"
            		).permitAll()
              
              .requestMatchers("/api/auth/logout").authenticated()
              .anyRequest().authenticated()
          )
          .authenticationProvider(authenticationProvider())
          .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
      return http.build();
   }
   @Bean
   public DaoAuthenticationProvider authenticationProvider() {
       DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
       provider.setUserDetailsService(userDetailsService);
       provider.setPasswordEncoder(passwordEncoder);
       return provider;
   }
   @Bean
   public AuthenticationManager authenticationManager(
           AuthenticationConfiguration config
   ) throws Exception {
       return config.getAuthenticationManager();
   }
}