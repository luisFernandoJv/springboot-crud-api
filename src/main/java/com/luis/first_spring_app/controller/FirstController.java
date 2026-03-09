package com.luis.first_spring_app.controller;
import com.luis.first_spring_app.domain.User;
import com.luis.first_spring_app.service.FirstService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")

public class FirstController {
    @Autowired

    private FirstService firstService;


    @GetMapping
    public String helloWord(){
        return firstService.helloWorld(" Luis");
    }

    @PostMapping("/{id}")

    public String firstPost(@PathVariable("id") String id, @RequestParam(value = "filter", defaultValue = "nenhum") String filter, @RequestBody User body){
        return "Hello Word" + filter;
    }


}