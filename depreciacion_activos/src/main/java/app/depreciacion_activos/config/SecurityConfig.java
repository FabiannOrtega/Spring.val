package app.depreciacion_activos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Permite CSS, JS...
                        .requestMatchers("/css/**", "/js/**", "/img/**", "/vendor/**").permitAll()
                        // Cualquier otra ruta (home, activos, etc) requiere login
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true) // Esto redirige al HomeController#inicio
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")            // Spring escuchará peticiones POST aquí
                        .logoutSuccessUrl("/login?logout") // Si sale bien, vuelve al login con mensaje
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );
        // Deshabilitar CSRF solo si tienes problemas con el POST del Logout
        // http.csrf(csrf -> csrf.disable());
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}