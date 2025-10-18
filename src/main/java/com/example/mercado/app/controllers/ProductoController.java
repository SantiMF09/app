package com.example.mercado.app.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.dto.ProductoDTO;
import com.example.mercado.app.services.producto.ProductoService;

@RestController
@RequestMapping("api/producto")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<ProductoDTO> getAll() {
        return productoService.findAll();
    }
    
    @GetMapping("/{id}")
    public ProductoDTO getById(@PathVariable Long id) {
        return productoService.findById(id);
    }

    public ProductoDTO create(ProductoDTO proveedor) {
        return productoService.save(proveedor);
    }

    public ProductoDTO update(ProductoDTO proveedor) {
        return productoService.update(proveedor);
    }

    public void delete(@PathVariable Long id) {
        productoService.deleteById(id);
    }
}
