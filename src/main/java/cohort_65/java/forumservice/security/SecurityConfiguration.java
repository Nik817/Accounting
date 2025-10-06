package cohort_65.java.forumservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/account/register").permitAll()

                .requestMatchers(HttpMethod.DELETE,"/account/user/{login}")
                .access(new WebExpressionAuthorizationManager("hasRole('ADMIN') or authentication.name == #login"))

                .requestMatchers(HttpMethod.PUT,"/account/user/{login}")
                .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))

                .requestMatchers(HttpMethod.PUT, "/account/user/{login}/role/{role}")
                .access(new WebExpressionAuthorizationManager("hasRole('ADMIN')"))

                .requestMatchers(HttpMethod.DELETE, "/account/user/{login}/role/{role}")
                .access(new WebExpressionAuthorizationManager("hasRole('ADMIN')"))

                .requestMatchers(HttpMethod.PUT, "/password")
                .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))

                .requestMatchers(HttpMethod.DELETE, "/post/{id}")
                .access(new WebExpressionAuthorizationManager("hasRole('ADMIN') or hasRole('MODER') or authentication.name == #login"))

                .requestMatchers(HttpMethod.PUT, "/post/{id}")
                .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))

                .requestMatchers(HttpMethod.GET, "/posts").permitAll()
                .requestMatchers(HttpMethod.POST, "/posts").permitAll()
        );
        return http.build();
    }
}



//package cohort_65.java.forumservice.security;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfiguration {
//
//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable())
//                .formLogin(Customizer.withDefaults())
//                .authorizeHttpRequests(authorize -> authorize
//                        .requestMatchers("/public").permitAll()
//
//                        .requestMatchers("/private").authenticated()
//
//                        .requestMatchers("/account/register").permitAll()
//
//                        .requestMatchers(HttpMethod.DELETE,"/account/user/{login}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('ADMIN') or authentication.name == #login"))
//
//                        .requestMatchers(HttpMethod.PUT,"/account/user/{login}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))
//
//                        .requestMatchers(HttpMethod.PUT, "/account/user/{login}/role/{role}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('ADMIN')"))
//
//                        .requestMatchers(HttpMethod.DELETE, "/account/user/{login}/role/{role}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('ADMIN')"))
//
//                        .requestMatchers(HttpMethod.PUT, "/password")
//                        .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))
//
//                        .requestMatchers(HttpMethod.DELETE, "/forum/post/{id}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('ADMIN') or hasRole('MODER') or authentication.name == #login"))
//
//                        .requestMatchers(HttpMethod.PUT, "/forum/post/{id}")
//                        .access(new WebExpressionAuthorizationManager("hasRole('MODER') or authentication.name == #login"))
//
//                        .requestMatchers(HttpMethod.GET, "/forum/posts").permitAll()
//                        .requestMatchers(HttpMethod.POST, "/forum/posts").permitAll()
//
//                        .anyRequest().authenticated()
//                );
//
//        return http.build();
//    }
//}