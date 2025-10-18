package com.example.mercado.app.services.proveedor;

import java.util.List;

import com.example.mercado.app.dto.ProveedorDTO;

public interface ProveedorService {
    
    ProveedorDTO findById(Long id);
    
    List<ProveedorDTO> findAll();
    
    ProveedorDTO save(ProveedorDTO proveedor);
    
    void deleteById(Long id);
    
    ProveedorDTO update(ProveedorDTO proveedor);
    
}
