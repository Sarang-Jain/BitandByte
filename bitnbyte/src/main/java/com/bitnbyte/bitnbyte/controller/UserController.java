//package com.bitnbyte.bitnbyte.controller;
//
//
//import com.bitnbyte.bitnbyte.entity.User;
//import com.bitnbyte.bitnbyte.service.MyUserDetailsService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/user")
//public class UserController {
//
//    @Autowired
//    MyUserDetailsService myUserDetailsService;
//
//    @PostMapping("/register")
//    public User createuser(@RequestBody User user){
//      return myUserDetailsService.registerUser(user);
//    }
//}
