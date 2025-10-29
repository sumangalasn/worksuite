package com.worksuite.config;
import com.worksuite.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain; import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    private final UserDetailsServiceImpl uds;
    private final JwtTokenProvider tokenProvider;
    public SecurityConfig(UserDetailsServiceImpl uds, JwtTokenProvider tokenProvider){ this.uds = uds; this.tokenProvider = tokenProvider; }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        JwtAuthenticationFilter f = new JwtAuthenticationFilter(tokenProvider, uds);
        http.csrf().disable()
            .authorizeHttpRequests()
            .requestMatchers("/api/auth/**","/h2-console/**").permitAll()
            .requestMatchers("/api/superadmin/**").hasAuthority("ROLE_SUPERADMIN")
            .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")
            .requestMatchers("/api/employee/**").hasAuthority("ROLE_EMPLOYEE")
            .requestMatchers("/api/client/**").hasAuthority("ROLE_CLIENT")
            .anyRequest().authenticated()
            .and().httpBasic();
        http.addFilterBefore(f, UsernamePasswordAuthenticationFilter.class);
        http.headers().frameOptions().disable();
        return http.build();
    }
    @Bean public PasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }
}
