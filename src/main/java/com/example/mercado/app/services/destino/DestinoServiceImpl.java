package com.example.mercado.app.services.destino;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mercado.app.dto.DestinoDTO;
import com.example.mercado.app.dto.DestinoMapper;
import com.example.mercado.app.entities.Destino;
import com.example.mercado.app.repositories.DestinoRepo;

@Service
public class DestinoServiceImpl implements DestinoService {

    private DestinoRepo destinoRepo;

    private DestinoMapper destinoMapper;

    public DestinoServiceImpl(DestinoRepo destinoRepo, DestinoMapper destinoMapper) {
        this.destinoRepo = destinoRepo;
        this.destinoMapper = destinoMapper;
    }
    
    @Override
    @Transactional(readOnly = true)
    public DestinoDTO findById(Long id) {
        // Implementar lógica aquí
        //En caso de que no se encuentre, devolver mensaje de error
        return destinoMapper.toDto(destinoRepo.findById(id).orElse(new Destino())); 
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<DestinoDTO> findAll() {
        // Implementar lógica aquí
        //En caso de que no se encuentren, devolver mensaje de error
        Iterable<Destino> destinos = destinoRepo.findAll();
        List<DestinoDTO> result = new ArrayList<>();

        for(Destino des : destinos){
            result.add(destinoMapper.toDto(des));
        }
        
        return result;  
    }
    
    @Override
    @Transactional
    public DestinoDTO save(DestinoDTO producto) {
        // Implementar lógica aquí
        //Comprobar campos
            //Obligatorio
            //Longitud
            //Tipo
        return destinoMapper.toDto(destinoRepo.save(destinoMapper.toEntity(producto)));
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Implementar lógica aquí
        //Comprobar si existe
        destinoRepo.deleteById(id);
    }
    
    @Override
    @Transactional
    public DestinoDTO update(DestinoDTO producto) {
        // Implementar lógica aquí
        if (destinoRepo.existsById(producto.getId())) {
            return destinoMapper.toDto(destinoRepo.save(destinoMapper.toEntity(producto)));
        }
        return null; // O lanzar una excepción si no existe
    }
}