package com.luis.first_spring_app.service;
import org.springframework.stereotype.Service;

@Service
public class FirstService {

    public String helloWorld(String name){
        return "HelloWord" + name;
    }

}
