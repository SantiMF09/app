package com.example.mercado.app.dto;

import com.example.mercado.app.entities.Destino;

public class DestinoMapper {

    public DestinoDTO toDto(Destino entity) {
        if (entity == null) return null;
        return new DestinoDTO(entity.getId(), entity.getNombre(), entity.getCodigo());
    }

    public Destino toEntity(DestinoDTO dto) {
        if (dto == null) return null;
        Destino entity = new Destino();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
        return entity;
    }

    public void updateEntityFromDto(DestinoDTO dto, Destino entity) {
        if (dto == null || entity == null) return;
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
    }
}
