//package com.bitnbyte.bitnbyte.security;
//
//import org.springframework.core.convert.converter.Converter;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.oauth2.jwt.Jwt;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//import static java.util.Arrays.stream;
//
//public class KeyCloakRoleReader implements Converter<Jwt, Collection<GrantedAuthority>> {
//
//
//    @Override
//    public Collection<GrantedAuthority> convert(Jwt source) {
//        Map<String, Object> realmAccess = (Map<String, Object>) source.getClaims().get("realm_access");
//        if (realmAccess == null || realmAccess.isEmpty()) {
//            return List.of();
//        }
//        Collection<GrantedAuthority> retrunValue= ((List<String>) realmAccess.get("roles")).stream()
//                .map(role->"ROLE" + role)
//                .map(SimpleGrantedAuthority ::new)
//                .collect(Collectors.toList());
//return retrunValue;
//    }
//
//}
