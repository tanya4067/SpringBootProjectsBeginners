package com.HelloWorld.com.HelloWorld.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController // combination of controller and response body annotations
public class HelloWorldController {
    //HTTP Request - We use this to map HTTP GET request onto specific handler method
    //http://localhost:8080/hello-world
    @GetMapping("/hello-world")
    public String HelloWorld()
    {
        return "Hello World";
    }
}
