package com.example.mercado.app.services.proveedor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.entities.Proveedor;
import com.example.mercado.app.repositories.ProveedorRepo;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    // Aquí se inyectaría el repositorio ProveedorRepo
    @Autowired
    private ProveedorRepo proveedorRepo;
    
    @Override
    @Transactional(readOnly = true)
    public Proveedor findById(Long id) {
        // Implementar lógica aquí
        return proveedorRepo.findById(id).orElse(null); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Proveedor> findAll() {
        // Implementar lógica aquí
        return (List<Proveedor>) proveedorRepo.findAll();  
    }
    
    @Override
    @Transactional
    public Proveedor save(Proveedor proveedor) {
        // Implementar lógica aquí
        return proveedorRepo.save(proveedor);
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        proveedorRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public Proveedor update(Proveedor proveedor) {
        // Implementar lógica aquí
        if (proveedorRepo.existsById(proveedor.getId())) {
            return proveedorRepo.save(proveedor);
        }
        return null; // O lanzar una excepción si no existe
    }
}
