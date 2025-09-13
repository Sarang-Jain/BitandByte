//package com.bitnbyte.bitnbyte.service;
//
//
//import com.bitnbyte.bitnbyte.entity.User;
//import com.bitnbyte.bitnbyte.repository.userRepository;
//import com.bitnbyte.bitnbyte.security.userPrincipal;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class MyUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private userRepository userrepository;
//
//
//    public User registerUser(User user){
//        user.setPassword(new BCryptPasswordEncoder(12).encode(user.getPassword()));
//        return userrepository.save(user);
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Optional<User> user = userrepository.findByUsername(username);
//        if(user.isEmpty()) throw new UsernameNotFoundException("User Name is not present");
//        return new userPrincipal(user.get());
//
//    }
//}
