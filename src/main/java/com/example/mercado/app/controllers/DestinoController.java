package com.example.mercado.app.controllers;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.dto.DestinoDTO;
import com.example.mercado.app.services.destino.DestinoService;

@RestController
@RequestMapping("api/destino")
public class DestinoController {
    
    private DestinoService destinoService;
    
    public DestinoController(DestinoService destinoService) {
        this.destinoService = destinoService;
    }

    @GetMapping
    public List<DestinoDTO> getAll() {
        return destinoService.findAll();
    }
    
    @GetMapping("/{id}")
    @Cacheable("destinos")
    public DestinoDTO getById(@PathVariable Long id) {
        return destinoService.findById(id);
    }

    public DestinoDTO create(DestinoDTO destino) {
        return destinoService.save(destino);
    }

    public DestinoDTO update(DestinoDTO destino) {
        return destinoService.update(destino);
    }

    public void delete(@PathVariable  Long id) {
        destinoService.deleteById(id);
    }
}
