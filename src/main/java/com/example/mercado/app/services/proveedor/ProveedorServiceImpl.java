package com.example.mercado.app.services.proveedor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.dto.ProveedorDTO;
import com.example.mercado.app.dto.ProveedorMapper;
import com.example.mercado.app.entities.Proveedor;
import com.example.mercado.app.repositories.ProveedorRepo;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    // Aquí se inyectaría el repositorio ProveedorRepo
    private ProveedorRepo proveedorRepo;

    private ProveedorMapper proveedorMapper;

    public ProveedorServiceImpl(ProveedorRepo proveedorRepo, ProveedorMapper proveedorMapper) {
        this.proveedorRepo = proveedorRepo;
        this.proveedorMapper = proveedorMapper;
    }
    
    @Override
    @Transactional(readOnly = true)
    public ProveedorDTO findById(Long id) {
        // Implementar lógica aquí
        return proveedorMapper.toDto(proveedorRepo.findById(id).orElse(new Proveedor())); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ProveedorDTO> findAll() {
        // Implementar lógica aquí
        Iterable<Proveedor> proveedores = proveedorRepo.findAll();
        List<ProveedorDTO> proveedorDTOs  = new ArrayList<>();

        for (Proveedor proveedor : proveedores) {
            proveedorDTOs.add(proveedorMapper.toDto(proveedor));
        }
        return proveedorDTOs;
    }
    @Override
    @Transactional
    public ProveedorDTO save(ProveedorDTO proveedor) {
        // Implementar lógica aquí
        return proveedorMapper.toDto(proveedorRepo.save(proveedorMapper.toEntity(proveedor)));
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        proveedorRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public ProveedorDTO update(ProveedorDTO proveedor) {
        // Implementar lógica aquí
        if (proveedorRepo.existsById(proveedor.getId())) {
            return proveedorMapper.toDto(proveedorRepo.save(proveedorMapper.toEntity(proveedor)));
        }
        return null; // O lanzar una excepción si no existe
    }
}
