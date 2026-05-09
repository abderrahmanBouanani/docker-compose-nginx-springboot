package com.ensaa.loadbalancing;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${HOSTNAME:Inconnu}")
    private String containerId;

    @GetMapping("/")
    public String hello() {
        return "Hello depuis l'instance Spring Boot ! Mon ID de conteneur est : " + containerId + "\n";
    }
}
