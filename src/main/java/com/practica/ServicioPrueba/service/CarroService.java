package com.practica.ServicioPrueba.service;

import com.practica.ServicioPrueba.Carro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class CarroService {
    private List<Carro> lista = new ArrayList<>(Arrays.asList(
            new Carro(1, "BMW x5", 800000.00),
            new Carro(2,"Audi A4",5000000.00),
            new Carro(3,"Mercedes-Benz",900000.0)
    ));


    public List<Carro> obtenerLista(){
        return lista;
    }

    public Carro buscarId(int id){
        return lista.stream()
                .filter(c -> c.getId()==(id))
                .findFirst()
                .orElse(null);
    }
}
