package com.example.mercado.app.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.entities.Proveedor;
import com.example.mercado.app.services.proveedor.ProveedorService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/proveedores")
public class ProveedorController {
    
    private ProveedorService proveedorService;
    
    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<Proveedor> getAll() {
        return proveedorService.findAll();
    }
    
    @GetMapping("/{id}")
    public Proveedor getById(Long id) {
        return proveedorService.findById(id);
    }

    public Proveedor create(Proveedor proveedor) {
        return proveedorService.save(proveedor);
    }

    public Proveedor update(Proveedor proveedor) {
        return proveedorService.update(proveedor);
    }

    public void delete(Long id) {
        proveedorService.deleteById(id);
    }
}
