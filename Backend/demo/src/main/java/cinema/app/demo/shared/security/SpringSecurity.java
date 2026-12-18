package cinema.app.demo.shared.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;



//HTTP, CORS, endpoint protection



@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SpringSecurity {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception 
    {
        http
            //CORS for frontend
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            //Disable CSRF — API is stateless
            .csrf(AbstractHttpConfigurer::disable)

            //Dont save HTTP sessions in memory
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            //Endpoint access
            .authorizeHttpRequests(auth -> auth

                //OpenAPI / Swagger UI 
                .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()

                //Public resources
                .requestMatchers(HttpMethod.GET, "/api/v1/movies/**", "/api/v1/screenings/**").permitAll()

                .requestMatchers(
                    "/api/v1/screenings/*/seats/*/lock",
                    "/api/v1/cart/**",
                    "/api/v1/orders/checkout",
                    "/api/v1/orders/*/status",
                    "/api/v1/payments/simulate",
                    "/api/v1/webhooks/payments",
                    "/ws/**"
                ).permitAll()

                //ADMIN panel
                .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")

                //User profile, order history - auth required
                .requestMatchers("/api/v1/users/me/**").authenticated()

                //All other resources require auth
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 -> 
                oauth2.jwt(jwt -> 
                    jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())
                )
            );
        return http.build();
    }


    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());
        return converter;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource()
    {
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type", "X-Cart-Session"));
        config.setExposedHeaders(List.of("Location"));
        config.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }


}
