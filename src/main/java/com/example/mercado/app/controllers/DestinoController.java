package com.example.mercado.app.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.entities.Destino;
import com.example.mercado.app.services.destino.DestinoService;

@RestController
@RequestMapping("api/destino")
public class DestinoController {
    
    private DestinoService destinoService;
    
    public DestinoController(DestinoService destinoService) {
        this.destinoService = destinoService;
    }

    @GetMapping
    public List<Destino> getAll() {
        return destinoService.findAll();
    }
    
    @GetMapping("/{id}")
    public Destino getById(Long id) {
        return destinoService.findById(id);
    }

    public Destino create(Destino destino) {
        return destinoService.save(destino);
    }

    public Destino update(Destino destino) {
        return destinoService.update(destino);
    }

    public void delete(Long id) {
        destinoService.deleteById(id);
    }
}
