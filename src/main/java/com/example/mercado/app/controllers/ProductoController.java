package com.example.mercado.app.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.entities.Producto;
import com.example.mercado.app.services.producto.ProductoService;

@RestController
@RequestMapping("api/producto")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> getAll() {
        return productoService.findAll();
    }
    
    @GetMapping("/{id}")
    public Producto getById(Long id) {
        return productoService.findById(id);
    }

    public Producto create(Producto proveedor) {
        return productoService.save(proveedor);
    }

    public Producto update(Producto proveedor) {
        return productoService.update(proveedor);
    }

    public void delete(Long id) {
        productoService.deleteById(id);
    }
}
