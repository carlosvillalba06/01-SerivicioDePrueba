package com.practica.ServicioPrueba.controller;

import com.practica.ServicioPrueba.Carro;
import com.practica.ServicioPrueba.service.CarroService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/carros")
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service){
        this.service = service;
    }

    @GetMapping
    public List<Carro> listar(){
        return service.obtenerLista();
    }

    @GetMapping("/{id}")
    public Carro buscar(@PathVariable int id){
        return service.buscarId(id);
    }
}
