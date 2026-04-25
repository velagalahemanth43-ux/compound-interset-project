package com.example.ci.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ci")
public class CIController {

@GetMapping
public double calculate(@RequestParam double p,
                        @RequestParam double r,
                        @RequestParam int t) {

    return p * Math.pow((1 + r/100), t);
}
}