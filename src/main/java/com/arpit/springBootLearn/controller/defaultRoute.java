package com.arpit.springBootLearn.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("main")
public class defaultRoute {

    @GetMapping("default")
    public String defaultRouteController(){
        return "This is the default route";
    }
}
