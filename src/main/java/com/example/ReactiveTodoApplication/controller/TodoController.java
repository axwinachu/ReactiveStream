package com.example.ReactiveTodoApplication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {
    @GetMapping("/")
    public Flux<TestingRecord> getAll(){
        List<String> li= Arrays.asList("aswin","abhi","aravind","jaffer");
        List<Integer> marks=Arrays.asList(89,67,89,78);
        return Flux.zip(Flux.fromIterable(li),Flux.fromIterable(marks),TestingRecord::new).log();

        
    }
}
