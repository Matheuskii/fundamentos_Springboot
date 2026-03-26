package br.com.senai.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/")
public class HelloController {


    @GetMapping
    public String aaaa() {
        return "Olá, Mundo!!";
    }


    @GetMapping("hello")
    public String olaMundo(@RequestParam(value = "nome", defaultValue = "mundo") String nome) {
        return "Olá, " + nome + "!!" +" idade desse bosta: ";
    }


}
