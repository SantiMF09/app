package com.example.mercado.app.services.producto;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.dto.ProductoDTO;
import com.example.mercado.app.dto.ProductoMapper;
import com.example.mercado.app.entities.Producto;
import com.example.mercado.app.repositories.ProductoRepo;

@Service
public class ProductoServiceImpl implements ProductoService{

   // Aquí se inyectaría el repositorio ProductoService
    private ProductoRepo productoRepo;

    private ProductoMapper productoMapper;

    public ProductoServiceImpl(ProductoRepo productoRepo, ProductoMapper productoMapper) {
        this.productoRepo = productoRepo;
        this.productoMapper = productoMapper;
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProductoDTO findById(Long id) {
        // Implementar lógica aquí
        return productoMapper.toDto(productoRepo.findById(id).orElse(new Producto())); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> findAll() {
        // Implementar lógica aquí
        Iterable<Producto> productos = productoRepo.findAll();
        List<ProductoDTO> productoDTOs = new ArrayList<>();

        for (Producto producto : productos) {
            productoDTOs.add(productoMapper.toDto(producto));
        }

        return productoDTOs;
    }
    
    @Override
    @Transactional
    public ProductoDTO save(ProductoDTO producto) {
        // Implementar lógica aquí
        return productoMapper.toDto(productoRepo.save(productoMapper.toEntity(producto)));
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        productoRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public ProductoDTO update(ProductoDTO producto) {
        // Implementar lógica aquí
        if (productoRepo.existsById(producto.getId())) {
            return productoMapper.toDto(productoRepo.save(productoMapper.toEntity(producto)));
        }
        return null; // O lanzar una excepción si no existe
    }
}