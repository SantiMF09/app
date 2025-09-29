package com.example.mercado.app.services.destino;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.entities.Destino;
import com.example.mercado.app.repositories.DestinoRepo;

@Service
public class DestinoServiceImpl implements DestinoService {

    @Autowired
    private DestinoRepo destinoRepo;
    
    @Override
    @Transactional(readOnly = true)
    public Destino findById(Long id) {
        // Implementar lógica aquí
        return destinoRepo.findById(id).orElse(null); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Destino> findAll() {
        // Implementar lógica aquí
        return (List<Destino>) destinoRepo.findAll();  
    }
    
    @Override
    @Transactional
    public Destino save(Destino producto) {
        // Implementar lógica aquí
        return destinoRepo.save(producto);
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        destinoRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public Destino update(Destino producto) {
        // Implementar lógica aquí
        if (destinoRepo.existsById(producto.getId())) {
            return destinoRepo.save(producto);
        }
        return null; // O lanzar una excepción si no existe
    }
}