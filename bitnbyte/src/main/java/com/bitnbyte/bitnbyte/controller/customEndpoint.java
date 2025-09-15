package com.bitnbyte.bitnbyte.controller;


import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;


//This class is created for customise acutator//
@Component
@Endpoint(id="custom")
public class customEndpoint {


    @ReadOperation
    public String getCustom(){
        return "This is custom Endpoint";
    }
}
