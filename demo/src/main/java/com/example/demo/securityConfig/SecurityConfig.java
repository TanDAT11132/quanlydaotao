package com.example.demo.securityConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import com.example.demo.servieces.TaiKhoanService;

import io.swagger.v3.oas.models.PathItem.HttpMethod;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	private final TaiKhoanService userDetailsService;

    public SecurityConfig(TaiKhoanService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        			.authorizeHttpRequests(auth -> auth
                    .requestMatchers("/Login").permitAll()
                    .requestMatchers(new AntPathRequestMatcher("/Khoa", "DELETE")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/Khoa", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/Khoa", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/Khoa", "PUT")).hasAnyAuthority("ADMIN")
                    
                    
                    // Chuyên ngành
                    .requestMatchers(new AntPathRequestMatcher("/ChuyenNganh", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/ChuyenNganh", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/ChuyenNganh", "PUT")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/ChuyenNganh", "DELETE")).hasAnyAuthority("ADMIN")
                    
                    // Lớp
                    .requestMatchers(new AntPathRequestMatcher("/Lop", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/Lop", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/Lop", "PUT")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/Lop", "DELETE")).hasAnyAuthority("ADMIN")
                    
                    // Sinh viên
                    .requestMatchers(new AntPathRequestMatcher("/SinhVien", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/SinhVien", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/SinhVien", "PUT")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/SinhVien", "DELETE")).hasAnyAuthority("ADMIN")
                    
                    // Môn học
                    .requestMatchers(new AntPathRequestMatcher("/MonHoc", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/MonHoc", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/MonHoc", "PUT")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/MonHoc", "DELETE")).hasAnyAuthority("ADMIN")
                    
                    // Giảng viên
                    .requestMatchers(new AntPathRequestMatcher("/GiangVien", "GET")).authenticated()
                    .requestMatchers(new AntPathRequestMatcher("/GiangVien", "POST")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/GiangVien", "PUT")).hasAnyAuthority("ADMIN")
                    .requestMatchers(new AntPathRequestMatcher("/GiangVien", "DELETE")).hasAnyAuthority("ADMIN")
                    .requestMatchers("/asset/**").permitAll()
                    
                    .requestMatchers("/TaiKhoan").hasAnyAuthority("ADMIN")
                    .anyRequest().authenticated()
                )
                .formLogin(login -> login
                    .loginPage("/Login")  
                    .loginProcessingUrl("/process-login") 
                    .defaultSuccessUrl("/Khoa", true) 
                    .permitAll()
                )
                .logout(logout -> logout
                	    .logoutUrl("/logout")  
                	    .logoutSuccessUrl("/Login?logout") 
                	    .invalidateHttpSession(true) 
                	    .deleteCookies("JSESSIONID") 
                	    .permitAll()
                	)
                .headers(headers -> headers
                        .cacheControl(cache -> cache.disable())
                    )
                .exceptionHandling(exception -> exception
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.sendRedirect("/error/405"); 
                        })
                    );

            return http.build();
        
	}

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

}
