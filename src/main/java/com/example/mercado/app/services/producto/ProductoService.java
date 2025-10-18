package com.example.mercado.app.services.producto;

import java.util.List;

import com.example.mercado.app.dto.ProductoDTO;


public interface ProductoService {

    ProductoDTO findById(Long id);
    
    List<ProductoDTO> findAll();
    
    ProductoDTO save(ProductoDTO producto);
    
    void deleteById(Long id);
    
    ProductoDTO update(ProductoDTO producto);
    
} 