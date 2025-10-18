package com.example.mercado.app.services.destino;

import java.util.List;

import com.example.mercado.app.dto.DestinoDTO;

public interface DestinoService {
    
    DestinoDTO findById(Long id);
    
    List<DestinoDTO> findAll();
    
    DestinoDTO save(DestinoDTO destino);
    
    void deleteById(Long id);
    
    DestinoDTO update(DestinoDTO destino);
    
}