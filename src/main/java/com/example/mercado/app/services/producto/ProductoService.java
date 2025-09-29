package com.example.mercado.app.services.producto;

import java.util.List;

import com.example.mercado.app.entities.Producto;

public interface ProductoService {

    Producto findById(Long id);
    
    List<Producto> findAll();
    
    Producto save(Producto producto);
    
    void deleteById(Long id);
    
    Producto update(Producto producto);
    
} 