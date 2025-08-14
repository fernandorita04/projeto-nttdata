package com.projeto.simulador.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
public class SimuladorController {

    private final RestTemplate restTemplate;

    public SimuladorController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/simular")
    public List<Map<String, Object>> simularPedidos() {
        return restTemplate.getForObject("http://catalogo-produtos/produtos", List.class);
    }
}
