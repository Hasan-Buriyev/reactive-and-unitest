package oss.com.react_and_unitest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain security(ServerHttpSecurity http) throws Exception {
        http.csrf(ServerHttpSecurity.CsrfSpec::disable);
        http.cors(ServerHttpSecurity.CorsSpec::disable);

        http.authorizeExchange(reg -> reg
                .pathMatchers("/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**").permitAll()
                .anyExchange().permitAll() // xohlasangiz .authenticated() qiling
        );

        // Basic yoqish (test uchun)
        http.httpBasic(ServerHttpSecurity.HttpBasicSpec::disable); // yoqmoqchi bo'lsangiz .and().httpBasic() (yoki remove disable)
        // JWT ni haqiqiy tekshirishni yoqmoqchi bo'lsangiz:
        // http.oauth2ResourceServer(oauth -> oauth.jwt());
        return http.build();
    }
}
