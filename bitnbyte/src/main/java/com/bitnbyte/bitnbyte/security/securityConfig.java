//package com.bitnbyte.bitnbyte.security;
//
//import org.apache.catalina.filters.HttpHeaderSecurityFilter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.convert.converter.Converter;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AbstractAuthenticationToken;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//@EnableMethodSecurity(prePostEnabled = true)
//@Configuration
//@EnableWebSecurity
//public class securityConfig {
//
//@Autowired
//   private UserDetailsService userDetailsService;
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        //Cross-Site Request Forgery (CSRF) is a type of attack where a malicious website tricks your browser into making unintended requests to another site where you're already authenticated — like your bank or email.
//        //Imagine you're logged into your bank in one tab, and you visit a shady site in another. That site could secretly send a request to your bank — like transferring money — and your browser would include your session cookies, making it look like you initiated the action./
//        http.csrf(csrf-> csrf.disable())
//                .authorizeHttpRequests(request ->{request.requestMatchers("/user/register").permitAll();
//                    request.requestMatchers(HttpMethod.GET,"/api/**").permitAll();
//                    request.anyRequest().authenticated();})
//                .oauth2ResourceServer(oauth2->oauth2.jwt(
//                        //Customizer.withDefaults()
//                        jwtSpec -> jwtSpec.jwtAuthenticationConverter(jwtAuthenticationConverter())));
//
//
////                .authenticationProvider(authenticationProvider())
////                .httpBasic(Customizer.withDefaults());
//        return http.build();
//
//    }
//
//    private Converter<Jwt,? extends AbstractAuthenticationToken> jwtAuthenticationConverter() {
//        JwtAuthenticationConverter jwtAuthenticationConverter= new JwtAuthenticationConverter();
//        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeyCloakRoleReader());
//        return jwtAuthenticationConverter;
//    }
////
////    @Bean
////    public PasswordEncoder passwordEncoder(){
////        return new BCryptPasswordEncoder();
////    }
////
////    @Bean
////    public UserDetailsService userDetailsService(){
////        UserDetails userDetails= User.builder()
////                .username("admin")
////                .password(passwordEncoder().encode("admin"))
////                .roles("ADMIN")
////                .build();
////        return new InMemoryUserDetailsManager(userDetails);
////    }
//
////    public AuthenticationProvider authenticationProvider(){
////        DaoAuthenticationProvider provider= new DaoAuthenticationProvider();
////        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
////        provider.setUserDetailsService(userDetailsService);
////        return provider;
////
////    }
////
////    @Bean
////    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
////        return config.getAuthenticationManager();
////    }
//}
