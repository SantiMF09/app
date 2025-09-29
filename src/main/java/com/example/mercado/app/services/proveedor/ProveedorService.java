package com.example.mercado.app.services.proveedor;

import java.util.List;

import com.example.mercado.app.entities.Proveedor;

public interface ProveedorService {
    
    Proveedor findById(Long id);
    
    List<Proveedor> findAll();
    
    Proveedor save(Proveedor proveedor);
    
    void deleteById(Long id);
    
    Proveedor update(Proveedor proveedor);
    
}
