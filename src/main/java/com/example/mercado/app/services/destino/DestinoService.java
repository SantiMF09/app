package com.example.mercado.app.services.destino;

import java.util.List;

import com.example.mercado.app.entities.Destino;

public interface DestinoService {
    
    Destino findById(Long id);
    
    List<Destino> findAll();
    
    Destino save(Destino destino);
    
    void deleteById(Long id);
    
    Destino update(Destino destino);
    
}