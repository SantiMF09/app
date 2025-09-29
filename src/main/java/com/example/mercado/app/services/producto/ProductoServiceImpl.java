package com.example.mercado.app.services.producto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.entities.Producto;
import com.example.mercado.app.repositories.ProductoRepo;

@Service
public class ProductoServiceImpl implements ProductoService{

   // Aquí se inyectaría el repositorio ProductoService
    @Autowired
    private ProductoRepo productoRepo;
    
    @Override
    @Transactional(readOnly = true)
    public Producto findById(Long id) {
        // Implementar lógica aquí
        return productoRepo.findById(id).orElse(null); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Producto> findAll() {
        // Implementar lógica aquí
        return (List<Producto>) productoRepo.findAll();  
    }
    
    @Override
    @Transactional
    public Producto save(Producto producto) {
        // Implementar lógica aquí
        return productoRepo.save(producto);
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        productoRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public Producto update(Producto producto) {
        // Implementar lógica aquí
        if (productoRepo.existsById(producto.getId())) {
            return productoRepo.save(producto);
        }
        return null; // O lanzar una excepción si no existe
    }
}