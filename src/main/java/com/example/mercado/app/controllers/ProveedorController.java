package com.example.mercado.app.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mercado.app.dto.ProveedorDTO;
import com.example.mercado.app.services.proveedor.ProveedorService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("api/proveedores")
public class ProveedorController {
    
    private ProveedorService proveedorService;
    
    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<ProveedorDTO> getAll() {
        return proveedorService.findAll();
    }
    
    @GetMapping("/{id}")
    public ProveedorDTO getById(@PathVariable Long id) {
        return proveedorService.findById(id);
    }

    public ProveedorDTO create(ProveedorDTO proveedor) {
        return proveedorService.save(proveedor);
    }

    public ProveedorDTO update(ProveedorDTO proveedor) {
        return proveedorService.update(proveedor);
    }

    public void delete(@PathVariable Long id) {
        proveedorService.deleteById(id);
    }
}
