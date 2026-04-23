package com.todocode.springsecurity.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloworldController {

    @GetMapping("/holaseg")
    public String secHelloWorld() {
        return "hola mundo todocode con seguridad";
    }

    @GetMapping("/holanoseg")
    public String noSecHelloworld() {
        return "hola mundo todocode Sin seguridad";
    }
}
